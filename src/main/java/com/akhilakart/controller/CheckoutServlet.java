package com.akhilakart.controller;

import com.akhilakart.dao.CartDAO;
import com.akhilakart.dao.OrderDAO;
import com.akhilakart.dao.ProductDAO;
import com.akhilakart.model.CartItem;
import com.akhilakart.model.Order;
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
import java.util.UUID;

@WebServlet(name = "CheckoutServlet", urlPatterns = {"/checkout"})
public class CheckoutServlet extends HttpServlet {
    private CartDAO cartDAO = new CartDAO();
    private OrderDAO orderDAO = new OrderDAO();
    private ProductDAO productDAO = new ProductDAO();

    private int getUserId(HttpServletRequest request) {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user != null) return user.getId();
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

        if (cartItems.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        // Verify that all items have sufficient stock available
        for (CartItem item : cartItems) {
            if (item.getProduct() != null) {
                Product freshProduct = productDAO.getProductById(item.getProduct().getId());
                if (freshProduct == null || freshProduct.getStock() < item.getQuantity() || freshProduct.getStock() <= 0) {
                    HttpSession session = request.getSession();
                    String pName = freshProduct != null ? freshProduct.getName() : "An item";
                    int available = freshProduct != null ? freshProduct.getStock() : 0;
                    session.setAttribute("flashMessage", "'" + pName + "' only has " + available + " unit(s) in stock. Please adjust your cart quantity.");
                    session.setAttribute("flashType", "danger");
                    response.sendRedirect(request.getContextPath() + "/cart");
                    return;
                }
            }
        }

        double totalAmount = 0.0;
        for (CartItem item : cartItems) {
            if (item.getProduct() != null) {
                totalAmount += item.getProduct().getPrice() * item.getQuantity();
            }
        }
        double deliveryCharges = (totalAmount > 500.0) ? 0.0 : 40.0;
        double finalPayable = totalAmount + deliveryCharges;

        request.setAttribute("cartItems", cartItems);
        request.setAttribute("totalAmount", totalAmount);
        request.setAttribute("deliveryCharges", deliveryCharges);
        request.setAttribute("finalPayable", finalPayable);

        request.getRequestDispatcher("/checkout.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = getUserId(request);
        List<CartItem> cartItems = cartDAO.getCartItems(userId);

        if (cartItems.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/cart");
            return;
        }

        // Validate stock availability before processing order
        for (CartItem item : cartItems) {
            if (item.getProduct() != null) {
                Product freshProduct = productDAO.getProductById(item.getProduct().getId());
                if (freshProduct == null || freshProduct.getStock() < item.getQuantity()) {
                    HttpSession session = request.getSession();
                    String pName = freshProduct != null ? freshProduct.getName() : "Item";
                    int available = freshProduct != null ? freshProduct.getStock() : 0;
                    session.setAttribute("flashMessage", "Unable to complete order: '" + pName + "' only has " + available + " unit(s) remaining in stock. Please update your cart.");
                    session.setAttribute("flashType", "danger");
                    response.sendRedirect(request.getContextPath() + "/cart");
                    return;
                }
            }
        }

        String fullName = request.getParameter("fullName");
        String address = request.getParameter("address");
        String city = request.getParameter("city");
        String pincode = request.getParameter("pincode");
        String phone = request.getParameter("phone");
        String paymentMethod = request.getParameter("paymentMethod");

        String fullDeliveryAddress = address + ", " + city + " - " + pincode;

        double totalAmount = 0.0;
        for (CartItem item : cartItems) {
            if (item.getProduct() != null) {
                totalAmount += item.getProduct().getPrice() * item.getQuantity();
            }
        }
        double deliveryCharges = (totalAmount > 500.0) ? 0.0 : 40.0;
        double finalPayable = totalAmount + deliveryCharges;

        String orderId = "AKH-" + (100000 + (int)(Math.random() * 900000));
        Order order = new Order(0, orderId, userId, fullName, fullDeliveryAddress, phone, finalPayable, paymentMethod, "CONFIRMED", null);

        boolean created = orderDAO.createOrder(order);
        if (created) {
            // Decrement the stock in database for each ordered product based on purchased quantity
            for (CartItem item : cartItems) {
                if (item.getProduct() != null) {
                    int prodId = item.getProduct().getId();
                    int orderedQty = item.getQuantity();
                    productDAO.decreaseStock(prodId, orderedQty);

                    // Update in-memory stock object for immediate display in order confirmation
                    int updatedStock = Math.max(0, item.getProduct().getStock() - orderedQty);
                    item.getProduct().setStock(updatedStock);
                }
            }

            // Clear cart
            cartDAO.clearCart(userId);
            HttpSession session = request.getSession();
            session.setAttribute("cartCount", 0);

            request.setAttribute("order", order);
            request.setAttribute("cartItems", cartItems);
            request.setAttribute("finalPayable", finalPayable);

            request.getRequestDispatcher("/order-success.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/checkout?error=failed");
        }
    }
}
