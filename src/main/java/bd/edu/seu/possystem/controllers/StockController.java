package bd.edu.seu.possystem.controllers;

import bd.edu.seu.possystem.HelloApplication;
import bd.edu.seu.possystem.models.Product;
import bd.edu.seu.possystem.services.ProductService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class StockController {

    @FXML
    public TableView<Product> stockTable;
    @FXML
    public TableColumn<Product, String> idCol;
    @FXML
    public TableColumn<Product, String> nameCol;
    @FXML
    public TableColumn<Product, Integer> qtyCol;
    @FXML
    public TextField searchField;
    @FXML
    public TextField updateQtyField;

    public final ProductService productService = new ProductService();
    public final ObservableList<Product> productList = FXCollections.observableArrayList();
    public FilteredList<Product> filteredList;

    @FXML
    public void initialize() {
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        filteredList = new FilteredList<>(productList, p -> true);
        
        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            filteredList.setPredicate(product -> {
                if (newValue == null || newValue.isEmpty()) {
                    return true;
                }
                String lowerCaseFilter = newValue.toLowerCase();
                if (product.getId().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                } else if (product.getName().toLowerCase().contains(lowerCaseFilter)) {
                    return true;
                }
                return false;
            });
        });

        stockTable.setItems(filteredList);
        refreshTable();
    }

    public void refreshTable() {
        productList.setAll(productService.getAllProducts());
    }

    @FXML
    public void handleUpdateStock() {
        Product selected = stockTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            try {
                int change = Integer.parseInt(updateQtyField.getText());
                if (selected.getQuantity() + change < 0) {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Stock cannot be negative!");
                    alert.showAndWait();
                    return;
                }
                if (productService.updateStock(selected.getId(), change)) {
                    refreshTable();
                    updateQtyField.clear();
                }
            } catch (NumberFormatException e) {
            }
        }
    }

    @FXML
    public void goBack() {
        HelloApplication.changeScene("welcomePage");
    }
}
