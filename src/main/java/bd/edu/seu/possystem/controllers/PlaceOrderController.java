package bd.edu.seu.possystem.controllers;

import bd.edu.seu.possystem.HelloApplication;
import bd.edu.seu.possystem.models.Order;
import bd.edu.seu.possystem.models.Product;
import bd.edu.seu.possystem.services.OrderService;
import bd.edu.seu.possystem.services.ProductService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class PlaceOrderController {

    @FXML
    public Label welcomeLabel;

    @FXML
    public TextField searchField;

    @FXML
    public TableView<Product> searchTable;

    @FXML
    public TableColumn<Product, String> searchNameCol;

    @FXML
    public TableColumn<Product, Double> searchPriceCol;

    @FXML
    public TableView<Product> cartTable;

    @FXML
    public TableColumn<Product, String> cartNameCol;

    @FXML
    public TableColumn<Product, Double> cartPriceCol;

    @FXML
    public TableColumn<Product, Integer> cartQtyCol;

    @FXML
    public Label totalLabel;

    @FXML
    public TextField quantityField;

    public ProductService productService = new ProductService();
    public OrderService orderService = new OrderService();
    public ObservableList<Product> allProducts = FXCollections.observableArrayList();
    public ObservableList<Product> cartList = FXCollections.observableArrayList();
    public double grandTotal = 0;

    @FXML
    public void initialize() {
        if (HelloApplication.currentUser != null) {
            welcomeLabel.setText("Welcome, " + HelloApplication.currentUser.getUsername() + " (" + HelloApplication.currentUser.getRole() + ")");
        }

        searchNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        searchPriceCol.setCellValueFactory(new PropertyValueFactory<>("price"));

        cartNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        cartPriceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        cartQtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));

        allProducts.setAll(productService.getAllProducts());
        searchTable.setItems(allProducts);
        cartTable.setItems(cartList);
    }

    @FXML
    public void handleSearch() {
        String search = searchField.getText().toLowerCase();
        ObservableList<Product> filtered = allProducts.filtered(p -> p.getName().toLowerCase().contains(search));
        searchTable.setItems(filtered);
    }

    @FXML
    public void handleAddToCart() {
        Product selected = searchTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Selection Error", "Please select a product first.");
            return;
        }

        int quantityToAdd;
        try {
            quantityToAdd = Integer.parseInt(quantityField.getText());
            if (quantityToAdd <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Input Error", "Please enter a valid positive quantity.");
            return;
        }

        if (selected.getQuantity() < quantityToAdd) {
            showAlert(Alert.AlertType.ERROR, "Stock Error", "Not enough stock available. Current stock: " + selected.getQuantity());
            return;
        }

        boolean exists = false;
        for (Product p : cartList) {
            if (p.getId().equals(selected.getId())) {
                p.setQuantity(p.getQuantity() + quantityToAdd);
                exists = true;
                break;
            }
        }
        if (!exists) {
            cartList.add(new Product(selected.getId(), selected.getName(), selected.getPrice(), quantityToAdd, selected.getCategory()));
        }
        
        quantityField.setText("1"); // Reset to default
        updateTotal();
        cartTable.refresh();
    }

    @FXML
    public void handleRemoveFromCart() {
        Product selected = cartTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            cartList.remove(selected);
            updateTotal();
        }
    }

    @FXML
    public void handlePlaceOrder() {
        if (cartList.isEmpty()) return;

        boolean success = true;
        for (Product p : cartList) {
            if (!productService.updateStock(p.getId(), -p.getQuantity())) {
                success = false;
            }
        }

        if (success) {
            String orderId = java.util.UUID.randomUUID().toString().substring(0, 8);
            // Calculate total quantity
            int totalQty = 0;
            for (Product p : cartList) {
                totalQty += p.getQuantity();
            }

            Order order = new Order(orderId, "Customer", grandTotal, java.time.LocalDateTime.now(), totalQty);
            
            if (orderService.saveOrder(order)) {
                String invoice = "Items List:\n";
                for (Product p : cartList) {
                    invoice += p.getName() + " - Price: " + p.getPrice() + " BDT (Quantity: " + p.getQuantity() + ")\n";
                }
                invoice += "\nGrand Total: " + String.format("%.2f", grandTotal) + " BDT";

                showAlert(Alert.AlertType.INFORMATION, "Invoice", invoice);
                
                cartList.clear();
                updateTotal();
                allProducts.setAll(productService.getAllProducts());
            } else {
                showAlert(Alert.AlertType.ERROR, "Database Error", "Failed to save the order to the database. Please check your connection or database schema.");
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Error", "Failed to update stock for some items.");
        }
    }

    public void updateTotal() {
        grandTotal = cartList.stream().mapToDouble(p -> p.getPrice() * p.getQuantity()).sum();
        totalLabel.setText(String.format("Total: %.2f BDT", grandTotal));
    }

    @FXML
    public void handleLogout() {
        HelloApplication.currentUser = null;
        HelloApplication.changeScene("loginPage");
    }

    @FXML
    public void goBack() {
        HelloApplication.changeScene("welcomePage");
    }

    public void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
