package bd.edu.seu.possystem.controllers;

import bd.edu.seu.possystem.HelloApplication;
import bd.edu.seu.possystem.models.Product;
import bd.edu.seu.possystem.services.ProductService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class ProductController {

    @FXML
    public TextField idField;

    @FXML
    public TextField nameField;

    @FXML
    public TextField priceField;

    @FXML
    public TextField quantityField;

    @FXML
    public TextField categoryField;

    @FXML
    public TableView<Product> productTable;

    @FXML
    public TableColumn<Product, String> idCol;

    @FXML
    public TableColumn<Product, String> nameCol;

    @FXML
    public TableColumn<Product, Double> priceCol;

    @FXML
    public TableColumn<Product, Integer> qtyCol;

    @FXML
    public TableColumn<Product, String> catCol;

    public ProductService productService = new ProductService();
    public ObservableList<Product> productList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        catCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        refreshTable();
    }

    public void refreshTable() {
        productList.setAll(productService.getAllProducts());
        productTable.setItems(productList);
    }

    @FXML
    public void handleAdd() {
        try {
            Product product = new Product(
                idField.getText(),
                nameField.getText(),
                Double.parseDouble(priceField.getText()),
                Integer.parseInt(quantityField.getText()),
                categoryField.getText()
            );
            if (product.getQuantity() < 0) {
                showAlert(Alert.AlertType.ERROR, "Error", "Quantity cannot be negative.");
                return;
            }
            if (productService.addProduct(product)) {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Product added successfully!");
                clearFields();
                refreshTable();
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Invalid price or quantity.");
        }
    }

    @FXML
    public void handleDelete() {
        Product selected = productTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            if (productService.deleteProduct(selected.getId())) {
                refreshTable();
            }
        }
    }

    @FXML
    public void goBack() {
        HelloApplication.changeScene("welcomePage");
    }

    public void clearFields() {
        idField.clear();
        nameField.clear();
        priceField.clear();
        quantityField.clear();
        categoryField.clear();
    }

    public void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
