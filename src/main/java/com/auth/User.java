package com.auth;

import java.sql.Timestamp;

public class User {

    private int       id;
    private String    fullName;
    private String    email;
    private String    passwordHash;
    private String    role;
    private boolean   isActive;
    private Timestamp createdAt;
    private Timestamp lastLogin;

    // ── Constructors ──────────────────────────
    public User() {}

    public User(String fullName, String email, String passwordHash) {
        this.fullName     = fullName;
        this.email        = email;
        this.passwordHash = passwordHash;
        this.role         = "user";
        this.isActive     = true;
    }

    // ── Getters ───────────────────────────────
    public int       getId()           { return id; }
    public String    getFullName()     { return fullName; }
    public String    getEmail()        { return email; }
    public String    getPasswordHash() { return passwordHash; }
    public String    getRole()         { return role; }
    public boolean   isActive()        { return isActive; }
    public Timestamp getCreatedAt()    { return createdAt; }
    public Timestamp getLastLogin()    { return lastLogin; }

    // ── Setters ───────────────────────────────
    public void setId(int id)                     { this.id = id; }
    public void setFullName(String fullName)      { this.fullName = fullName; }
    public void setEmail(String email)            { this.email = email; }
    public void setPasswordHash(String hash)      { this.passwordHash = hash; }
    public void setRole(String role)              { this.role = role; }
    public void setActive(boolean active)         { this.isActive = active; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    public void setLastLogin(Timestamp lastLogin) { this.lastLogin = lastLogin; }
}