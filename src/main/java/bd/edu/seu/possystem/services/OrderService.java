package bd.edu.seu.possystem.services;

import bd.edu.seu.possystem.interfaces.OrderInterface;
import bd.edu.seu.possystem.models.Order;
import bd.edu.seu.possystem.utils.ConnectionSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderService implements OrderInterface {

    @Override
    public boolean saveOrder(Order order) {
        String sql = "INSERT INTO orders (id, customer_name, total_amount, order_date, total_quantity) VALUES (?, ?, ?, ?, ?)";
        Connection connection = ConnectionSingleton.getConnection();
        try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
            
            preparedStatement.setString(1, order.getId());
            preparedStatement.setString(2, order.getCustomerName());
            preparedStatement.setDouble(3, order.getTotalAmount());
            preparedStatement.setTimestamp(4, Timestamp.valueOf(order.getOrderDate()));
            preparedStatement.setInt(5, order.getTotalQuantity());
            
            int rows = preparedStatement.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("CRITICAL: Failed to save order to database!");
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "SELECT * FROM orders";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                orders.add(new Order(
                        resultSet.getString("id"),
                        resultSet.getString("customer_name"),
                        resultSet.getDouble("total_amount"),
                        resultSet.getTimestamp("order_date").toLocalDateTime(),
                        resultSet.getInt("total_quantity")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }
}
