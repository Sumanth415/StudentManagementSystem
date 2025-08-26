package com.sms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Simple JDBC connection helper.
 * Reads from environment variables if present:
 *   DB_URL, DB_USER, DB_PASSWORD
 * Falls back to the hard-coded defaults below.
 */
public class DBConnection {

    // Default values (edit as needed)
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "your_password";

    public static Connection getConnection() throws SQLException {
        String url = getenvOrDefault("DB_URL", DEFAULT_URL);
        String user = getenvOrDefault("DB_USER", DEFAULT_USER);
        String pass = getenvOrDefault("DB_PASSWORD", DEFAULT_PASSWORD);

        // Modern MySQL Connector/J doesn't require Class.forName, but it's harmless for older setups.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ignored) {}

        return DriverManager.getConnection(url, user, pass);
    }

    private static String getenvOrDefault(String key, String def) {
        String v = System.getenv(key);
        return (v == null || v.trim().isEmpty()) ? def : v;
    }
}