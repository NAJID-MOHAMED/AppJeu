//kali@najid2003
package com.app;
import com.model.User; // Add this line at the top
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		ServletContext context = getServletContext();
		List<User> users = (List<User>) context.getAttribute("users");

		if (users == null) {
			users = new ArrayList<>();
			context.setAttribute("users", users);
		}

		// Check if email already exists
		boolean emailExists = users.stream().anyMatch(user -> user.getEmail().equals(email));

		if (!emailExists) {
			users.add(new User(name, email, password));
			response.sendRedirect("index.jsp?message=registered");
		} else {
			response.sendRedirect("index.jsp?error=emailExists");
		}
	}
}
