package com.auth;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

	    private static final String URL      = "jdbc:oracle:thin:@localhost:1521:ORCLDB";
	    private static final String USERNAME = "advjava";
	    private static final String PASSWORD = "subba";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("❌ DB Connection failed: " + e.getMessage());
            return null;
        }
    }
}