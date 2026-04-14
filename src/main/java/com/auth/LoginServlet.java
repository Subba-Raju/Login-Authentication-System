 package com.auth;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    // GET → show login page
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect("login.html");
    }

    // POST → process login
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Step 1: Read form data
        String email    = req.getParameter("email").trim().toLowerCase();
        String password = req.getParameter("password");
        String ip       = req.getRemoteAddr();

        UserDAO dao = new UserDAO();

        // Step 2: Look up user by email
        User user = dao.findByEmail(email);

        // Step 3: Verify password using BCrypt
        if (user == null || !PasswordUtil.verifyPassword(password, user.getPasswordHash())) {
            // Log failed attempt
            dao.logLoginAttempt(email, ip, "failed");
            res.sendRedirect("login.html?error=invalid");
            return;
        }

        // Step 4: Create a server-side session
        HttpSession session = req.getSession(true); // true = create new session
        session.setAttribute("userId",   user.getId());
        session.setAttribute("userEmail", user.getEmail());
        session.setAttribute("userName",  user.getFullName());
        session.setAttribute("userRole",  user.getRole());
        session.setMaxInactiveInterval(30 * 60); // Session expires after 30 minutes

        // Step 5: Update last login timestamp in DB
        dao.updateLastLogin(user.getId());

        // Step 6: Log successful attempt
        dao.logLoginAttempt(email, ip, "success");

        // Step 7: Redirect to dashboard
        res.sendRedirect("DashboardServlet");
    }
}