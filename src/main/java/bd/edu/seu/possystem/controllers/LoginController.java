package bd.edu.seu.possystem.controllers;

import bd.edu.seu.possystem.HelloApplication;
import bd.edu.seu.possystem.models.User;
import bd.edu.seu.possystem.services.UserService;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.sql.SQLException;

public class LoginController {

    @FXML
    public ImageView image;

    @FXML
    public PasswordField passwordField;

    @FXML
    public TextField usernameTextField;

    @FXML
    public void goToRegistration() {
        HelloApplication.changeScene("registrationPage");
    }

    @FXML
    public void loginSubmitEvent() {
        try {
            String loginUsername = usernameTextField.getText().trim();
            String loginPassword = passwordField.getText().trim();
            System.out.println(loginUsername + " " + loginPassword);

            if (loginUsername.isEmpty() || loginPassword.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill up all information");
                alert.showAndWait();
                return;
            }
            UserService userService = new UserService();
            User login = userService.loginIn(loginUsername, loginPassword);

            if (login != null) {
                usernameTextField.clear();
                passwordField.clear();

                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Login Done!");
                alert.showAndWait();

                HelloApplication.currentUser = login;
                HelloApplication.changeScene("welcomePage");
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Invalid Username or Password!");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @FXML
    void goToIntro(MouseEvent event) {
        HelloApplication.changeScene("introPage");
    }

}



