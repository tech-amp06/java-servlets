package com.practice;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:postgresql://localhost:5432/TestDB";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "postTech25";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (SQLException | ClassNotFoundException exception) {
            System.out.println(exception);
            return null;
        }
    }
}
