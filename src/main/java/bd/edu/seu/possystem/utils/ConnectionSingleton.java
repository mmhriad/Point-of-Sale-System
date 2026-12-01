package bd.edu.seu.possystem.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionSingleton {
    private static final String DB_Host = "localhost";
    private static final int DB_PORT = 3306;
    private static final String DB_USER = "root";
    private static final String DB_NAME = "pos_system";
    private static final String DB_PASSWORD = "riad1181";
    private static final String DB_URL = "jdbc:mysql://"+DB_Host+":"+DB_PORT+"/"+DB_NAME;

    private static Connection connection;
    private static ConnectionSingleton instance = new ConnectionSingleton();

    private ConnectionSingleton(){
        try{
            connection = DriverManager.getConnection(DB_URL,DB_USER,DB_PASSWORD);
            checkSchema();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private void checkSchema() {
        try (var stmt = connection.createStatement()) {
            // Check if total_quantity column exists in orders table
            try {
                stmt.execute("SELECT total_quantity FROM orders LIMIT 1");
            } catch (SQLException e) {
                // Column missing, add it
                System.out.println("Migrating Schema: Adding total_quantity to orders table...");
                stmt.execute("ALTER TABLE orders ADD COLUMN total_quantity INT DEFAULT 1");
            }
        } catch (SQLException e) {
            // Ignore if table doesn't exist yet (will be created by other means or is a bigger issue)
            e.printStackTrace();
        }
    }
    public static Connection getConnection(){
        return connection;
    }
}

