package bd.edu.seu.possystem.interfaces;

import bd.edu.seu.possystem.models.User;

import java.sql.SQLException;

public interface UserInterface {
    User loginIn(String username, String password) throws SQLException;
}
