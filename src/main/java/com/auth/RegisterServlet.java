package com.auth;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {

    // GET → show the register page
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.sendRedirect("register.html");
    }

    // POST → process the register form
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Step 1: Read form fields
        String fullName = req.getParameter("fullName").trim();
        String email    = req.getParameter("email").trim().toLowerCase();
        String password = req.getParameter("password");
        String confirm  = req.getParameter("confirmPassword");

        // Step 2: Server-side validation
        if (fullName.isEmpty() || email.isEmpty() || password.isEmpty()) {
            res.sendRedirect("register.html?error=empty");
            return;
        }

        if (!password.equals(confirm)) {
            res.sendRedirect("register.html?error=mismatch");
            return;
        }

        if (password.length() < 6) {
            res.sendRedirect("register.html?error=short");
            return;
        }

        UserDAO dao = new UserDAO();

        // Step 3: Check if email already registered
        if (dao.emailExists(email)) {
            res.sendRedirect("register.html?error=exists");
            return;
        }

        // Step 4: Hash the password (NEVER store plain text)
        String hashedPassword = PasswordUtil.hashPassword(password);

        // Step 5: Save user to database
        User newUser = new User(fullName, email, hashedPassword);
        boolean success = dao.registerUser(newUser);

        // Step 6: Redirect with result
        if (success) {
            res.sendRedirect("login.html?registered=true");
        } else {
            res.sendRedirect("register.html?error=failed");
        }
    }
}