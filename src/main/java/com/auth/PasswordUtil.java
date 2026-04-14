package com.auth;

import at.favre.lib.crypto.bcrypt.BCrypt;

public class PasswordUtil {

    // Cost factor — higher = slower = more secure (10-12 is standard)
    private static final int COST = 12;

    /**
     * Hashes a plain-text password.
     * Call this during REGISTRATION before saving to DB.
     *
     * Example: "myPassword123" → "$2a$12$abc...xyz" (60 chars)
     */
    public static String hashPassword(String plainPassword) {
        return BCrypt.withDefaults()
                     .hashToString(COST, plainPassword.toCharArray());
    }

    /**
     * Verifies a plain-text password against a stored hash.
     * Call this during LOGIN.
     *
     * Returns true if password matches, false if wrong.
     */
    public static boolean verifyPassword(String plainPassword, String storedHash) {
        BCrypt.Result result = BCrypt.verifyer()
                                     .verify(plainPassword.toCharArray(), storedHash);
        return result.verified;
    }
}