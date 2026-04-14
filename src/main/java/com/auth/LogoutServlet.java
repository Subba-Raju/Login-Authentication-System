package com.auth;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Step 1: Get the current session
        HttpSession session = req.getSession(false);

        // Step 2: Destroy it completely (removes all session data)
        if (session != null) {
            session.invalidate();
        }

        // Step 3: Clear the session cookie from browser
        Cookie cookie = new Cookie("JSESSIONID", "");
        cookie.setMaxAge(0);           // expire immediately
        cookie.setPath("/");
        res.addCookie(cookie);

        // Step 4: Redirect to login page with logout confirmation
        res.sendRedirect("login.html?logout=true");
    }
}