package bd.edu.seu.possystem.controllers;

import bd.edu.seu.possystem.HelloApplication;
import bd.edu.seu.possystem.models.User;
import bd.edu.seu.possystem.models.UserType;
import bd.edu.seu.possystem.services.UserService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;

import java.net.URL;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class RegistrationController implements Initializable {

    @FXML
    public ImageView image;

    @FXML
    public PasswordField passwordField;

    @FXML
    public PasswordField reEnterPasswordField;

    @FXML
    public ComboBox<UserType> roleTypeComboBox;

    @FXML
    public TextField usernameTextField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        ObservableList<UserType> observableList = FXCollections.observableArrayList(UserType.values());
        roleTypeComboBox.setItems(observableList);
    }

    @FXML
    public void goToLogin() {
        HelloApplication.changeScene("loginPage");
    }

    @FXML
    public void registerSubmitEvent() {
        try {
            String regUsername = usernameTextField.getText().trim();
            String regPassword = passwordField.getText().trim();
            String regReEnterPassword = reEnterPasswordField.getText().trim();
            UserType userType = roleTypeComboBox.getValue();
            System.out.println(regUsername + " " + regPassword + " " + regReEnterPassword + " " + userType);

            if (regUsername.isEmpty() || regPassword.isEmpty() || regReEnterPassword.isEmpty() || userType == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill up all information");
                alert.showAndWait();
                return;
            }
            if (!regPassword.equals(regReEnterPassword)) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Password Mismatch!");
                alert.showAndWait();
                return;
            }
            UserService userService = new UserService();
            User reg = userService.register(regUsername, regPassword, regReEnterPassword, String.valueOf(userType));

            if (reg != null) {
                usernameTextField.clear();
                passwordField.clear();
                reEnterPasswordField.clear();

                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Registration Successful!");
                alert.showAndWait();

                HelloApplication.currentUser = reg;
                HelloApplication.changeScene("loginPage");
            } else {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Registration Failed! Username might already exist.");
                alert.showAndWait();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}
