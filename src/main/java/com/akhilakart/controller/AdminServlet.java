package com.akhilakart.controller;

import com.akhilakart.dao.OrderDAO;
import com.akhilakart.dao.ProductDAO;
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

@WebServlet(name = "AdminServlet", urlPatterns = {"/admin", "/admin/*"})
public class AdminServlet extends HttpServlet {
    private ProductDAO productDAO = new ProductDAO();
    private OrderDAO orderDAO = new OrderDAO();

    private boolean checkAdmin(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !user.isAdmin()) {
            session.setAttribute("authError", "Access Denied: Only Admin can access the Admin Dashboard, Add products, or Delete products. Please log in with admin credentials.");
            response.sendRedirect(request.getContextPath() + "/login?role=admin");
            return false;
        }
        return true;
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!checkAdmin(request, response)) {
            return;
        }

        String search = request.getParameter("search");
        String category = request.getParameter("category");

        List<Product> products;
        if ((search != null && !search.trim().isEmpty()) || (category != null && !category.trim().isEmpty())) {
            products = productDAO.getFilteredProducts(category, null, null, null, "newest", search);
        } else {
            products = productDAO.getAllProducts();
        }

        List<String> categories = productDAO.getAllCategories();
        List<Order> orders = orderDAO.getAllOrders();

        int totalProducts = productDAO.getTotalCount();
        int lowStockCount = 0;
        for (Product p : products) {
            if (p.getStock() < 10) lowStockCount++;
        }

        request.setAttribute("products", products);
        request.setAttribute("categories", categories);
        request.setAttribute("orders", orders);
        request.setAttribute("totalProducts", totalProducts);
        request.setAttribute("lowStockCount", lowStockCount);
        request.setAttribute("searchQuery", search);
        request.setAttribute("selectedCategory", category);

        request.getRequestDispatcher("/admin.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        if (!checkAdmin(request, response)) {
            return;
        }

        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        if ("add".equalsIgnoreCase(action)) {
            try {
                String name = request.getParameter("name");
                String category = request.getParameter("category");
                String brand = request.getParameter("brand");
                double price = Double.parseDouble(request.getParameter("price"));
                double originalPrice = Double.parseDouble(request.getParameter("originalPrice"));
                String imageUrl = request.getParameter("imageUrl");
                String description = request.getParameter("description");
                int stock = Integer.parseInt(request.getParameter("stock"));
                boolean assured = "on".equalsIgnoreCase(request.getParameter("assured")) || "true".equalsIgnoreCase(request.getParameter("assured"));

                if (imageUrl == null || imageUrl.trim().isEmpty()) {
                    imageUrl = "https://images.unsplash.com/photo-1526170375885-4d8ecf77b99f?w=600&auto=format&fit=crop&q=80";
                }

                Product p = new Product(0, name, category, brand, price, originalPrice, imageUrl, description, 4.5, 1, stock, assured);
                boolean success = productDAO.addProduct(p);

                if (success) {
                    session.setAttribute("flashMessage", "Product '" + name + "' was successfully added to the catalog!");
                    session.setAttribute("flashType", "success");
                } else {
                    session.setAttribute("flashMessage", "Failed to add product. Please check the values.");
                    session.setAttribute("flashType", "danger");
                }
            } catch (Exception e) {
                session.setAttribute("flashMessage", "Error adding product: " + e.getMessage());
                session.setAttribute("flashType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }

        if ("delete".equalsIgnoreCase(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                Product p = productDAO.getProductById(id);
                String pName = p != null ? p.getName() : "ID #" + id;

                boolean deleted = productDAO.deleteProduct(id);
                if (deleted) {
                    session.setAttribute("flashMessage", "Product '" + pName + "' has been permanently deleted from catalog.");
                    session.setAttribute("flashType", "success");
                } else {
                    session.setAttribute("flashMessage", "Could not delete product with ID " + id);
                    session.setAttribute("flashType", "danger");
                }
            } catch (Exception e) {
                session.setAttribute("flashMessage", "Error deleting product: " + e.getMessage());
                session.setAttribute("flashType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }

        if ("update".equalsIgnoreCase(action)) {
            try {
                int id = Integer.parseInt(request.getParameter("id"));
                String name = request.getParameter("name");
                String category = request.getParameter("category");
                String brand = request.getParameter("brand");
                double price = Double.parseDouble(request.getParameter("price"));
                double originalPrice = Double.parseDouble(request.getParameter("originalPrice"));
                String imageUrl = request.getParameter("imageUrl");
                String description = request.getParameter("description");
                int stock = Integer.parseInt(request.getParameter("stock"));

                Product p = new Product(id, name, category, brand, price, originalPrice, imageUrl, description, 4.5, 1, stock, true);
                productDAO.updateProduct(p);
                session.setAttribute("flashMessage", "Product updated successfully!");
                session.setAttribute("flashType", "success");
            } catch (Exception e) {
                session.setAttribute("flashMessage", "Error updating product: " + e.getMessage());
                session.setAttribute("flashType", "danger");
            }
            response.sendRedirect(request.getContextPath() + "/admin");
            return;
        }

        response.sendRedirect(request.getContextPath() + "/admin");
    }
}
