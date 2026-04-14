package com.auth;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/DashboardServlet")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // ── SECURITY CHECK ─────────────────────
        // Step 1: Get current session (false = don't create new)
        HttpSession session = req.getSession(false);

        // Step 2: If no session or session expired → force login
        if (session == null || session.getAttribute("userId") == null) {
            res.sendRedirect("login.html?error=session");
            return;
        }

        // Step 3: Read user info from session
        String userName  = (String) session.getAttribute("userName");
        String userEmail = (String) session.getAttribute("userEmail");
        String userRole  = (String) session.getAttribute("userRole");
        int    userId    = (int)    session.getAttribute("userId");

        // Step 4: Render the dashboard HTML
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();

        out.println("<!DOCTYPE html><html lang='en'><head>");
        out.println("<meta charset='UTF-8'/>");
        out.println("<title>Dashboard – Auth System</title>");
        out.println("<link rel='stylesheet' href='css/auth-style.css'/>");
        out.println("</head><body>");

        // Navbar
        out.println("<nav class='navbar'>");
        out.println("  <div class='nav-brand'>🔐 Auth System</div>");
        out.println("  <div class='nav-right'>");
        out.println("    <span class='nav-user'>👤 " + userName + "</span>");
        out.println("    <a href='LogoutServlet' class='btn-logout'>Logout</a>");
        out.println("  </div>");
        out.println("</nav>");

        out.println("<div class='dashboard-container'>");

        // Welcome banner
        out.println("<div class='welcome-banner'>");
        out.println("  <h1>Welcome back, " + userName + "! 👋</h1>");
        out.println("  <p>You are successfully logged in.</p>");
        out.println("</div>");

        // Info cards
        out.println("<div class='cards-row'>");

        // Card 1 - User ID
        out.println("<div class='info-card'>");
        out.println("  <div class='card-icon'>🆔</div>");
        out.println("  <div class='card-label'>User ID</div>");
        out.println("  <div class='card-value'>#" + userId + "</div>");
        out.println("</div>");

        // Card 2 - Email
        out.println("<div class='info-card'>");
        out.println("  <div class='card-icon'>📧</div>");
        out.println("  <div class='card-label'>Email</div>");
        out.println("  <div class='card-value'>" + userEmail + "</div>");
        out.println("</div>");

        // Card 3 - Role
        out.println("<div class='info-card'>");
        out.println("  <div class='card-icon'>🛡️</div>");
        out.println("  <div class='card-label'>Role</div>");
        out.println("  <div class='card-value role-badge'>" + userRole.toUpperCase() + "</div>");
        out.println("</div>");

        // Card 4 - Session status
        out.println("<div class='info-card'>");
        out.println("  <div class='card-icon'>✅</div>");
        out.println("  <div class='card-label'>Session</div>");
        out.println("  <div class='card-value'>Active</div>");
        out.println("</div>");

        out.println("</div>"); // /cards-row

        // Security info box
        out.println("<div class='security-box'>");
        out.println("  <h3>🔒 Security Features Active</h3>");
        out.println("  <ul>");
        out.println("    <li>✅ Password stored as BCrypt hash (never plain text)</li>");
        out.println("    <li>✅ Server-side session management (30 min timeout)</li>");
        out.println("    <li>✅ Login attempts logged with IP address</li>");
        out.println("    <li>✅ Email uniqueness enforced at DB level</li>");
        out.println("    <li>✅ SQL Injection prevented with PreparedStatements</li>");
        out.println("  </ul>");
        out.println("</div>");

        out.println("</div>"); // /dashboard-container
        out.println("</body></html>");
    }
}