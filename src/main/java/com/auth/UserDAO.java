package com.auth;

import java.sql.*;

public class UserDAO {

    // ─────────────────────────────────────────
    //  1. REGISTER — save new user to DB
    // ─────────────────────────────────────────
    public boolean registerUser(User user) {
        String sql = "INSERT INTO users (full_name, email, password_hash, role) " +
                     "VALUES (?, ?, ?, 'user')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getFullName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPasswordHash());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            // Duplicate email returns false (UNIQUE constraint)
            System.out.println("❌ Register error: " + e.getMessage());
            return false;
        }
    }

    // ─────────────────────────────────────────
    //  2. FIND USER BY EMAIL — used during login
    // ─────────────────────────────────────────
    public User findByEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ? AND is_active = TRUE";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setFullName(rs.getString("full_name"));
                u.setEmail(rs.getString("email"));
                u.setPasswordHash(rs.getString("password_hash"));
                u.setRole(rs.getString("role"));
                u.setActive(rs.getBoolean("is_active"));
                u.setCreatedAt(rs.getTimestamp("created_at"));
                u.setLastLogin(rs.getTimestamp("last_login"));
                return u;
            }

        } catch (SQLException e) {
            System.out.println("❌ FindByEmail error: " + e.getMessage());
        }
        return null; // user not found
    }

    // ─────────────────────────────────────────
    //  3. CHECK EMAIL EXISTS — used at registration
    // ─────────────────────────────────────────
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM users WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;

        } catch (SQLException e) {
            System.out.println("❌ EmailExists error: " + e.getMessage());
        }
        return false;
    }

    // ─────────────────────────────────────────
    //  4. UPDATE LAST LOGIN — called after success
    // ─────────────────────────────────────────
    public void updateLastLogin(int userId) {
        String sql = "UPDATE users SET last_login = NOW() WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("❌ UpdateLastLogin error: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────
    //  5. LOG LOGIN ATTEMPT — for security audit
    // ─────────────────────────────────────────
    public void logLoginAttempt(String email, String ip, String status) {
        String sql = "INSERT INTO login_logs (email, ip_address, status) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, ip);
            ps.setString(3, status);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println("❌ LogAttempt error: " + e.getMessage());
        }
    }
}