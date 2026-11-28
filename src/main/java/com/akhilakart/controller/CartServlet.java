package com.akhilakart.controller;

import com.akhilakart.dao.CartDAO;
import com.akhilakart.dao.ProductDAO;
import com.akhilakart.model.CartItem;
import com.akhilakart.model.Product;
import com.akhilakart.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "CartServlet", urlPatterns = {"/cart"})
public class CartServlet extends HttpServlet {
    private CartDAO cartDAO = new CartDAO();
    private ProductDAO productDAO = new ProductDAO();

    private int getUserId(HttpServletRequest request) {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user != null) {
            return user.getId();
        }
        // Guest user session ID
        Integer guestId = (Integer) session.getAttribute("guestUserId");
        if (guestId == null) {
            guestId = (int) (System.currentTimeMillis() % 1000000) + 1000;
            session.setAttribute("guestUserId", guestId);
        }
        return guestId;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getUserId(request);
        List<CartItem> cartItems = cartDAO.getCartItems(userId);

        double totalMRP = 0.0;
        double totalDiscount = 0.0;
        double totalAmount = 0.0;
        int totalItemsCount = 0;

        for (CartItem item : cartItems) {
            if (item.getProduct() != null) {
                totalMRP += item.getProduct().getOriginalPrice() * item.getQuantity();
                totalAmount += item.getProduct().getPrice() * item.getQuantity();
                totalItemsCount += item.getQuantity();
            }
        }
        totalDiscount = totalMRP - totalAmount;
        double deliveryCharges = (totalAmount > 500.0 || totalAmount == 0.0) ? 0.0 : 40.0;
        double finalPayable = totalAmount + deliveryCharges;

        request.setAttribute("cartItems", cartItems);
        request.setAttribute("totalMRP", totalMRP);
        request.setAttribute("totalDiscount", totalDiscount);
        request.setAttribute("deliveryCharges", deliveryCharges);
        request.setAttribute("totalAmount", totalAmount);
        request.setAttribute("finalPayable", finalPayable);
        request.setAttribute("totalItemsCount", totalItemsCount);

        HttpSession session = request.getSession();
        session.setAttribute("cartCount", totalItemsCount);

        request.getRequestDispatcher("/cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getUserId(request);
        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        if ("add".equalsIgnoreCase(action)) {
            String prodIdStr = request.getParameter("productId");
            String qtyStr = request.getParameter("quantity");
            int quantity = 1;
            try {
                if (qtyStr != null) quantity = Integer.parseInt(qtyStr);
                if (quantity < 1) quantity = 1;
                int productId = Integer.parseInt(prodIdStr);

                Product p = productDAO.getProductById(productId);
                if (p != null) {
                    if (p.getStock() <= 0) {
                        session.setAttribute("flashMessage", "'" + p.getName() + "' is currently out of stock!");
                        session.setAttribute("flashType", "danger");
                    } else {
                        int currentInCart = cartDAO.getProductQuantityInCart(userId, productId);
                        if (currentInCart + quantity > p.getStock()) {
                            int allowed = p.getStock() - currentInCart;
                            if (allowed > 0) {
                                cartDAO.addToCart(userId, productId, allowed);
                                session.setAttribute("flashMessage", "Added " + allowed + " unit(s) of '" + p.getName() + "'. Maximum available stock (" + p.getStock() + ") reached.");
                                session.setAttribute("flashType", "warning");
                            } else {
                                session.setAttribute("flashMessage", "You already have all available units (" + p.getStock() + ") of '" + p.getName() + "' in your cart.");
                                session.setAttribute("flashType", "warning");
                            }
                        } else {
                            cartDAO.addToCart(userId, productId, quantity);
                            session.setAttribute("flashMessage", p.getName() + " added to your cart!");
                            session.setAttribute("flashType", "success");
                        }
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }

            // Redirect either to cart or back to referrer
            String redirect = request.getParameter("redirect");
            if ("cart".equalsIgnoreCase(redirect)) {
                response.sendRedirect(request.getContextPath() + "/cart");
            } else {
                String referer = request.getHeader("referer");
                if (referer != null) {
                    response.sendRedirect(referer);
                } else {
                    response.sendRedirect(request.getContextPath() + "/cart");
                }
            }
            return;
        }

        if ("update".equalsIgnoreCase(action)) {
            try {
                int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
                int quantity = Integer.parseInt(request.getParameter("quantity"));

                // Verify product stock limits
                List<CartItem> cartItems = cartDAO.getCartItems(userId);
                CartItem matchedItem = null;
                for (CartItem ci : cartItems) {
                    if (ci.getId() == cartItemId) {
                        matchedItem = ci;
                        break;
                    }
                }

                if (matchedItem != null && matchedItem.getProduct() != null) {
                    Product freshProd = productDAO.getProductById(matchedItem.getProduct().getId());
                    int maxStock = freshProd != null ? freshProd.getStock() : matchedItem.getProduct().getStock();
                    if (quantity > maxStock) {
                        cartDAO.updateQuantity(cartItemId, maxStock);
                        session.setAttribute("flashMessage", "Only " + maxStock + " units available in stock for '" + matchedItem.getProduct().getName() + "'. Quantity adjusted.");
                        session.setAttribute("flashType", "warning");
                    } else {
                        cartDAO.updateQuantity(cartItemId, quantity);
                    }
                } else {
                    cartDAO.updateQuantity(cartItemId, quantity);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        if ("remove".equalsIgnoreCase(action)) {
            try {
                int cartItemId = Integer.parseInt(request.getParameter("cartItemId"));
                cartDAO.removeFromCart(cartItemId);
                session.setAttribute("flashMessage", "Item removed from cart");
                session.setAttribute("flashType", "info");
            } catch (Exception e) {
                e.printStackTrace();
            }
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        if ("clear".equalsIgnoreCase(action)) {
            cartDAO.clearCart(userId);
            session.setAttribute("flashMessage", "Cart has been cleared");
            session.setAttribute("flashType", "info");
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/cart");
    }
}
