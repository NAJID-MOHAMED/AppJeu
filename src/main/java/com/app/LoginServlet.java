package com.app;

import com.model.User;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        ServletContext context = getServletContext();
        List<User> users = (List<User>) context.getAttribute("users");

        if (users != null) {
            // Check if user exists and password matches
            for (User user : users) {
                if (user.getEmail().equals(email) && user.getPassword().equals(password)) {
                    HttpSession session = request.getSession();
                    session.setAttribute("user", user); // Store the full User object
                    response.sendRedirect("Home.jsp");
                    return;
                }
            }
        }

        // If no match, redirect with an error
        response.sendRedirect("index.jsp?error=invalidLogin");
    }
}
