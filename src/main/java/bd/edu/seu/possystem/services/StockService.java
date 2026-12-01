package bd.edu.seu.possystem.services;

import bd.edu.seu.possystem.interfaces.StockInterface;
import bd.edu.seu.possystem.models.Stock;
import bd.edu.seu.possystem.utils.ConnectionSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StockService implements StockInterface {

    @Override
    public List<Stock> getAllStock() {
        List<Stock> stocks = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "SELECT id, name, quantity FROM products";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                stocks.add(new Stock(
                        resultSet.getString("id"),
                        resultSet.getString("name"),
                        resultSet.getInt("quantity")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return stocks;
    }

    @Override
    public boolean updateStockLevel(String productId, int newQuantity) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "UPDATE products SET quantity = ? WHERE id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, newQuantity);
            preparedStatement.setString(2, productId);
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
