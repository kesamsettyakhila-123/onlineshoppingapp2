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

@WebServlet(name = "HomeServlet", urlPatterns = {"", "/home"})
public class HomeServlet extends HttpServlet {
    private ProductDAO productDAO = new ProductDAO();
    private CartDAO cartDAO = new CartDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Featured deals of the day
        List<Product> deals = productDAO.getDealsOfTheDay(6);
        request.setAttribute("deals", deals);

        // Featured category products
        List<Product> mobiles = productDAO.getProductsByCategory("Mobiles");
        if (mobiles.size() > 6) mobiles = mobiles.subList(0, 6);
        request.setAttribute("mobiles", mobiles);

        List<Product> electronics = productDAO.getProductsByCategory("Electronics");
        if (electronics.size() > 6) electronics = electronics.subList(0, 6);
        request.setAttribute("electronics", electronics);

        List<Product> fashion = productDAO.getProductsByCategory("Fashion");
        if (fashion.size() > 6) fashion = fashion.subList(0, 6);
        request.setAttribute("fashion", fashion);

        List<Product> appliances = productDAO.getProductsByCategory("Appliances");
        if (appliances.size() > 6) appliances = appliances.subList(0, 6);
        request.setAttribute("appliances", appliances);

        // All categories
        List<String> categories = productDAO.getAllCategories();
        request.setAttribute("categories", categories);

        // Cart count for session
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        int userId = user != null ? user.getId() : 999;
        session.setAttribute("cartCount", cartDAO.getCartCount(userId));

        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
