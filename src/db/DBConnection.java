package db;

import java.sql.*;

public class DBConnection {
    static final String URL  = "jdbc:mysql://localhost:3306/smart_management";
    static final String USER = "root";
    static final String PASS = "Kiran@2004"; // ← put YOUR mysql password here

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}