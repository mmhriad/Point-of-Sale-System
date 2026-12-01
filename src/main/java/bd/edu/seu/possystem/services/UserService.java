package bd.edu.seu.possystem.services;
import bd.edu.seu.possystem.interfaces.UserInterface;
import bd.edu.seu.possystem.models.User;
import bd.edu.seu.possystem.utils.ConnectionSingleton;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserService implements UserInterface {
    @Override
    public User loginIn(String username, String password) throws SQLException {
        Connection connection = ConnectionSingleton.getConnection();
        String sql = "SELECT * FROM login WHERE username = ? AND password = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, username);
        preparedStatement.setString(2, password);
        ResultSet resultSet = preparedStatement.executeQuery();

        if (resultSet.next()) {
            User user = new User();
            user.setUsername(resultSet.getString("username"));
            user.setRole(resultSet.getString("role"));
            return user;
        }
        return null;
    }

    public User register(String username, String password, String reEnterPassword, String role) throws SQLException {
        Connection connection = ConnectionSingleton.getConnection();
        String sql = "INSERT INTO login VALUES (?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setString(1, username);
        preparedStatement.setString(2, password);
        preparedStatement.setString(3, role);
        int newRow = preparedStatement.executeUpdate();

        if (newRow > 0) {
            return new User(username, password, reEnterPassword, role);
        }
        return null;
    }
}

