package bd.edu.seu.possystem.controllers;

import bd.edu.seu.possystem.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;

public class IntroductionController {

    @FXML
    void goToLogin(ActionEvent event) {
        HelloApplication.changeScene("loginPage");

    }

}
