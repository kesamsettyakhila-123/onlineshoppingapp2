package com.akhilakart.controller;

import com.akhilakart.dao.CartDAO;
import com.akhilakart.dao.ProductDAO;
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

@WebServlet(name = "ProductServlet", urlPatterns = {"/products", "/product"})
public class ProductServlet extends HttpServlet {
    private ProductDAO productDAO = new ProductDAO();
    private CartDAO cartDAO = new CartDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        // Update cart count
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        int userId = user != null ? user.getId() : 999;
        session.setAttribute("cartCount", cartDAO.getCartCount(userId));

        if ("/product".equals(path)) {
            // View single product details
            String idParam = request.getParameter("id");
            if (idParam != null) {
                try {
                    int id = Integer.parseInt(idParam);
                    Product product = productDAO.getProductById(id);
                    if (product != null) {
                        request.setAttribute("product", product);

                        // Similar products in the same category
                        List<Product> similar = productDAO.getProductsByCategory(product.getCategory());
                        similar.removeIf(p -> p.getId() == product.getId());
                        if (similar.size() > 4) similar = similar.subList(0, 4);
                        request.setAttribute("similarProducts", similar);

                        request.getRequestDispatcher("/product-detail.jsp").forward(request, response);
                        return;
                    }
                } catch (NumberFormatException ignored) {}
            }
            response.sendRedirect(request.getContextPath() + "/products");
            return;
        }

        // Product Catalog / Search / Filter (/products)
        String category = request.getParameter("category");
        String search = request.getParameter("search");
        String brand = request.getParameter("brand");
        String sort = request.getParameter("sort");
        String minPriceStr = request.getParameter("minPrice");
        String maxPriceStr = request.getParameter("maxPrice");

        Double minPrice = null;
        Double maxPrice = null;

        try {
            if (minPriceStr != null && !minPriceStr.trim().isEmpty()) {
                minPrice = Double.parseDouble(minPriceStr);
            }
            if (maxPriceStr != null && !maxPriceStr.trim().isEmpty()) {
                maxPrice = Double.parseDouble(maxPriceStr);
            }
        } catch (NumberFormatException ignored) {}

        List<Product> products = productDAO.getFilteredProducts(category, minPrice, maxPrice, brand, sort, search);
        List<String> categories = productDAO.getAllCategories();

        request.setAttribute("products", products);
        request.setAttribute("categories", categories);
        request.setAttribute("selectedCategory", category);
        request.setAttribute("searchQuery", search);
        request.setAttribute("selectedSort", sort);
        request.setAttribute("minPrice", minPriceStr);
        request.setAttribute("maxPrice", maxPriceStr);
        request.setAttribute("totalFound", products.size());

        request.getRequestDispatcher("/products.jsp").forward(request, response);
    }
}
