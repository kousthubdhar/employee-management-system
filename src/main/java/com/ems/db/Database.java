package com.ems.db;

import java.sql.*;

public final class Database {
    private static final String URL = "jdbc:sqlite:employee_management.db";
    private Database() {}

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void initialize() throws SQLException {
        try (Connection c = getConnection(); Statement s = c.createStatement()) {
            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS employees (
                  id INTEGER PRIMARY KEY AUTOINCREMENT,
                  name TEXT NOT NULL,
                  email TEXT NOT NULL UNIQUE,
                  phone TEXT,
                  department TEXT,
                  designation TEXT,
                  salary REAL NOT NULL DEFAULT 0,
                  joining_date TEXT
                )
                """);
            s.executeUpdate("""
                CREATE TABLE IF NOT EXISTS admins (
                  username TEXT PRIMARY KEY,
                  password TEXT NOT NULL
                )
                """);
            try (PreparedStatement p = c.prepareStatement(
                    "INSERT OR IGNORE INTO admins(username,password) VALUES(?,?)")) {
                p.setString(1, "admin");
                p.setString(2, "admin123");
                p.executeUpdate();
            }
        }
    }

    public static boolean authenticate(String username, String password) {
        String sql = "SELECT 1 FROM admins WHERE username=? AND password=?";
        try (Connection c = getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, username);
            p.setString(2, password);
            try (ResultSet rs = p.executeQuery()) { return rs.next(); }
        } catch (SQLException e) { return false; }
    }
}
