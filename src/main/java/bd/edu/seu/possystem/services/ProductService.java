package bd.edu.seu.possystem.services;

import bd.edu.seu.possystem.models.Product;
import bd.edu.seu.possystem.utils.ConnectionSingleton;

import bd.edu.seu.possystem.interfaces.ProductInterface;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ProductService implements ProductInterface {

    public List<Product> getAllProducts() {
        List<Product> products = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "SELECT * FROM products";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                products.add(new Product(
                        resultSet.getString("id"),
                        resultSet.getString("name"),
                        resultSet.getDouble("price"),
                        resultSet.getInt("quantity"),
                        resultSet.getString("category")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return products;
    }

    public boolean addProduct(Product product) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, product.getId());
            preparedStatement.setString(2, product.getName());
            preparedStatement.setDouble(3, product.getPrice());
            preparedStatement.setInt(4, product.getQuantity());
            preparedStatement.setString(5, product.getCategory());

            boolean added = preparedStatement.executeUpdate() > 0;
            if (added && product.getQuantity() > 0) {
                // Initial stock is also a purchase
                PurchaseService purchaseService = new PurchaseService();
                purchaseService.addPurchase(new bd.edu.seu.possystem.models.Purchase(
                    java.util.UUID.randomUUID().toString(),
                    product.getName(),
                    product.getQuantity(),
                    product.getPrice() * 0.7, 
                    LocalDateTime.now()
                ));
            }
            return added;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStock(String productId, int quantityChange) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "UPDATE products SET quantity = quantity + ? WHERE id = ? AND (quantity + ?) >= 0";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, quantityChange);
            preparedStatement.setString(2, productId);
            preparedStatement.setInt(3, quantityChange);
            boolean updated = preparedStatement.executeUpdate() > 0;

            if (updated && quantityChange > 0) {
                // Record this as a purchase for reporting
                try {
                    String query = "SELECT name, price FROM products WHERE id = ?";
                    PreparedStatement ps = connection.prepareStatement(query);
                    ps.setString(1, productId);
                    ResultSet rs = ps.executeQuery();
                    if (rs.next()) {
                        String name = rs.getString("name");
                        double price = rs.getDouble("price");
                        PurchaseService purchaseService = new PurchaseService();
                        purchaseService.addPurchase(new bd.edu.seu.possystem.models.Purchase(
                            java.util.UUID.randomUUID().toString(),
                            name,
                            quantityChange,
                            price * 0.7, LocalDateTime.now()
                        ));
                    }
                } catch (Exception e) {
                    System.err.println("Failed to record purchase: " + e.getMessage());
                }
            }
            return updated;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteProduct(String productId) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "DELETE FROM products WHERE id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, productId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
