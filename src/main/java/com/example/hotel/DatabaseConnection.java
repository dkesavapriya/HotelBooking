package com.example.hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String USER = "root";  // your DB username
    private static final String PASS = "Password"; // your DB password

    public static Connection getConnection() {
        try {
            // Load MySQL Driver (IMPORTANT)
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            return DriverManager.getConnection(URL, USER, PASS);

        } catch (ClassNotFoundException e) {
            System.out.println("❌ MySQL JDBC Driver NOT found!");
            e.printStackTrace();
            return null;
        } 
        catch (SQLException e) {
            System.out.println("❌ Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
        
    }
}
