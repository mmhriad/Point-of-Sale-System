package bd.edu.seu.possystem.controllers;
import bd.edu.seu.possystem.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
public class DashboardController {

    @FXML
    public TextField dashboardUsername;

    @FXML
    public TextField dashboardRole;

    @FXML
    public void initialize() {
        if (HelloApplication.currentUser != null) {
            dashboardUsername.setText(HelloApplication.currentUser.getUsername());
            dashboardRole.setText(HelloApplication.currentUser.getRole());
        }
    }

    @FXML
    public void goToStock() {
        HelloApplication.changeScene("stockPage");
    }

    @FXML
    public void goToLogin() {
        HelloApplication.currentUser = null;
        HelloApplication.changeScene("loginPage");
    }

    @FXML
    public void goToPlaceAndOrder() {
        HelloApplication.changeScene("placeOrderPage");
    }

    @FXML
    public void goToProductDetails() {
        HelloApplication.changeScene("productPage");
    }

    @FXML
    public void goToPurchase() {
        try {
            if (HelloApplication.currentUser == null) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Session Error: No user logged In.");
                alert.showAndWait();
                return;
            }

            String role = HelloApplication.currentUser.getRole();

            if ("Admin".equalsIgnoreCase(role)) {
                HelloApplication.changeScene("purchasePage");
            } else {
                Alert alert = new Alert(javafx.scene.control.Alert.AlertType.WARNING,
                    "Access Denied! Only 'Admin' can access this.");
                alert.showAndWait();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
