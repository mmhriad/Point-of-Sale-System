package bd.edu.seu.possystem.services;

import bd.edu.seu.possystem.interfaces.PurchaseInterface;
import bd.edu.seu.possystem.models.Purchase;
import bd.edu.seu.possystem.utils.ConnectionSingleton;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PurchaseService implements PurchaseInterface {

    @Override
    public boolean addPurchase(Purchase purchase) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "INSERT INTO purchases (id, product_name, quantity, unit_price, purchase_date) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, purchase.getId());
            preparedStatement.setString(2, purchase.getProductName());
            preparedStatement.setInt(3, purchase.getQuantity());
            preparedStatement.setDouble(4, purchase.getUnitPrice());
            preparedStatement.setTimestamp(5, Timestamp.valueOf(purchase.getPurchaseDate()));
            return preparedStatement.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Purchase> getAllPurchases() {
        List<Purchase> purchases = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "SELECT * FROM purchases";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                purchases.add(new Purchase(
                        resultSet.getString("id"),
                        resultSet.getString("product_name"),
                        resultSet.getInt("quantity"),
                        resultSet.getDouble("unit_price"),
                        resultSet.getTimestamp("purchase_date").toLocalDateTime()
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return purchases;
    }

    public double getTotalSales(java.time.LocalDate date) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "SELECT total_amount, order_date FROM orders";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            double total = 0.0;
            while (resultSet.next()) {
                Timestamp sqlDate = resultSet.getTimestamp("order_date");
                if (sqlDate != null && sqlDate.toLocalDateTime().toLocalDate().equals(date)) {
                    total += resultSet.getDouble("total_amount");
                }
            }
            return total;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public double getTotalPurchases(java.time.LocalDate date) {
        try {
            Connection connection = ConnectionSingleton.getConnection();
            String sql = "SELECT quantity, unit_price, purchase_date FROM purchases";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            double total = 0.0;
            while (resultSet.next()) {
                Timestamp sqlDate = resultSet.getTimestamp("purchase_date");
                if (sqlDate != null && sqlDate.toLocalDateTime().toLocalDate().equals(date)) {
                    total += (resultSet.getInt("quantity") * resultSet.getDouble("unit_price"));
                }
            }
            return total;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public List<bd.edu.seu.possystem.models.Transaction> getAllTransactions(java.time.LocalDate date) {
        List<bd.edu.seu.possystem.models.Transaction> transactions = new ArrayList<>();
        try {
            Connection connection = ConnectionSingleton.getConnection();

            String salesSql = "SELECT id, 'Sale' as type, customer_name as description, total_quantity as quantity, total_amount as amount, order_date as txn_date FROM orders";
            Statement salesStmt = connection.createStatement();
            ResultSet rsSales = salesStmt.executeQuery(salesSql);
            while (rsSales.next()) {
                Timestamp sqlDate = rsSales.getTimestamp("txn_date");
                if (sqlDate != null && sqlDate.toLocalDateTime().toLocalDate().equals(date)) {
                    transactions.add(new bd.edu.seu.possystem.models.Transaction(0, rsSales.getString("type"), rsSales.getString("description"), rsSales.getInt("quantity"), rsSales.getDouble("amount"), sqlDate.toLocalDateTime()));
                }
            }

            String purchaseSql = "SELECT id, 'Purchase' as type, product_name as description, quantity, (quantity * unit_price) as amount, purchase_date as txn_date FROM purchases";
            Statement purStmt = connection.createStatement();
            ResultSet rsPur = purStmt.executeQuery(purchaseSql);
            while (rsPur.next()) {
                Timestamp sqlDate = rsPur.getTimestamp("txn_date");
                if (sqlDate != null && sqlDate.toLocalDateTime().toLocalDate().equals(date)) {
                    transactions.add(new bd.edu.seu.possystem.models.Transaction(0, rsPur.getString("type"), rsPur.getString("description"), rsPur.getInt("quantity"), rsPur.getDouble("amount"), sqlDate.toLocalDateTime()));
                }
            }

            transactions.sort((a, b) -> b.getDate().compareTo(a.getDate()));

            for (int i = 0; i < transactions.size(); i++) {
                transactions.get(i).setSerialNumber(i + 1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return transactions;
    }
}
