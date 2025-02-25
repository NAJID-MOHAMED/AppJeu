package com.app;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*") // Apply filter to all pages
public class AuthFilter implements Filter {

	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		HttpServletResponse res = (HttpServletResponse) response;
		HttpSession session = req.getSession(false);

		String path = req.getRequestURI();

		// Allow access to login, registration, and public pages
		boolean isPublicPage = path.endsWith("index.jsp") || path.endsWith("login") || path.endsWith("register");

		if (session != null && session.getAttribute("user") != null || isPublicPage) {
			chain.doFilter(request, response); // Proceed if logged in or accessing public pages
		} else {
			res.sendRedirect("index.jsp?error=unauthorized"); // Redirect to login if not authenticated
		}
	}

	public void init(FilterConfig fConfig) throws ServletException {
		// Initialization logic if needed
	}

	public void destroy() {
		// Cleanup logic if needed
	}
}
