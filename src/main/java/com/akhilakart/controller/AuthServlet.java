package com.akhilakart.controller;

import com.akhilakart.dao.UserDAO;
import com.akhilakart.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "AuthServlet", urlPatterns = {"/login", "/logout", "/register"})
public class AuthServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if ("/logout".equals(path)) {
            HttpSession session = request.getSession(false);
            if (session != null) {
                session.invalidate();
            }
            HttpSession newSession = request.getSession(true);
            newSession.setAttribute("flashMessage", "You have been successfully logged out.");
            newSession.setAttribute("flashType", "info");
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }

        // View login or register page
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String path = request.getServletPath();
        HttpSession session = request.getSession();

        if ("/login".equals(path)) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String quickRole = request.getParameter("quickRole");

            // Quick demo buttons
            if ("admin".equalsIgnoreCase(quickRole)) {
                username = "admin";
                password = "admin123";
            } else if ("user".equalsIgnoreCase(quickRole)) {
                username = "user";
                password = "user123";
            }

            User user = userDAO.authenticate(username, password);
            if (user != null) {
                session.setAttribute("user", user);
                session.removeAttribute("authError");
                session.setAttribute("flashMessage", "Welcome back, " + user.getFullName() + "!");
                session.setAttribute("flashType", "success");

                if (user.isAdmin()) {
                    response.sendRedirect(request.getContextPath() + "/admin");
                } else {
                    String redirect = request.getParameter("redirect");
                    if (redirect != null && !redirect.trim().isEmpty() && !redirect.contains("login")) {
                        response.sendRedirect(redirect);
                    } else {
                        response.sendRedirect(request.getContextPath() + "/home");
                    }
                }
            } else {
                session.setAttribute("authError", "Invalid username or password. Please try again.");
                response.sendRedirect(request.getContextPath() + "/login");
            }
            return;
        }

        if ("/register".equals(path)) {
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String fullName = request.getParameter("fullName");
            String email = request.getParameter("email");

            User newUser = new User(0, username, password, fullName, email, "CUSTOMER");
            boolean created = userDAO.register(newUser);

            if (created) {
                session.setAttribute("user", newUser);
                session.setAttribute("flashMessage", "Account created successfully! Welcome to Akhila Mart.");
                session.setAttribute("flashType", "success");
                response.sendRedirect(request.getContextPath() + "/home");
            } else {
                session.setAttribute("authError", "Registration failed. Username might already be taken.");
                response.sendRedirect(request.getContextPath() + "/login?tab=register");
            }
        }
    }
}
