package utils;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MyDB {

    // Database credentials
    private static final String URL =
            "jdbc:mysql://localhost:3306/messages";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    // Singleton instance
    private static MyDB instance;

    // JDBC connection
    private Connection connection;

    // Private constructor (Singleton)
    private MyDB() {
        try {
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to database successfully");
        } catch (SQLException e) {
            System.out.println("Database connection error: " + e.getMessage());
        }
    }

    // Get Singleton instance
    public static MyDB getInstance() {
        if (instance == null) {
            instance = new MyDB();
        }
        return instance;
    }

    // Get JDBC connection
    public Connection getConnection() {
        return connection;
    }
}
