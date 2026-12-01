package bd.edu.seu.possystem.controllers;

import bd.edu.seu.possystem.HelloApplication;
import bd.edu.seu.possystem.models.Transaction;
import bd.edu.seu.possystem.services.PurchaseService;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import static javafx.scene.paint.Color.BLUE;
import static javafx.scene.paint.Color.RED;

public class PurchaseController {

    @FXML
    public TableView<Transaction> purchaseTable;

    @FXML
    public TableColumn<Transaction, Integer> idCol;

    @FXML
    public TableColumn<Transaction, String> typeCol;

    @FXML
    public TableColumn<Transaction, String> productCol;

    @FXML
    public TableColumn<Transaction, Integer> qtyCol;

    @FXML
    public TableColumn<Transaction, Double> priceCol;

    @FXML
    public TableColumn<Transaction, String> dateCol;

    @FXML
    public DatePicker datePicker;

    @FXML
    public Label netReportLabel;

    @FXML
    public Label totalSalesLabel;

    @FXML
    public Label totalPurchasesLabel;

    public PurchaseService purchaseService = new PurchaseService();

    @FXML
    public void initialize() {
        try {
            idCol.setCellValueFactory(new PropertyValueFactory<>("serialNumber"));
            typeCol.setCellValueFactory(new PropertyValueFactory<>("type"));
            productCol.setCellValueFactory(new PropertyValueFactory<>("description"));
            qtyCol.setCellValueFactory(new PropertyValueFactory<>("quantity"));
            priceCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
            
            dateCol.setCellValueFactory(cellData -> {
                java.time.LocalDateTime date = cellData.getValue().getDate();
                return new SimpleStringProperty(date.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            });

            datePicker.setValue(java.time.LocalDate.now());
            handleShowReport();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void handleShowReport() {
        try {
            java.time.LocalDate date = datePicker.getValue();
            if (date != null) {
                ObservableList<Transaction> transactions = FXCollections.observableArrayList(purchaseService.getAllTransactions(date));
                purchaseTable.setItems(transactions);

                double sales = purchaseService.getTotalSales(date);
                double purchases = purchaseService.getTotalPurchases(date);
                double net = sales - purchases;

                totalSalesLabel.setText(String.format("Total Sales: %.2f BDT", sales));
                totalPurchasesLabel.setText(String.format("Total Purchases: %.2f BDT", purchases));
                netReportLabel.setText(String.format("Net Revenue: %.2f BDT", net));

                if (net < 0) {
                    netReportLabel.setTextFill(RED);
                } else {
                    netReportLabel.setTextFill(BLUE);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            netReportLabel.setText("Report Error!");
        }
    }

    @FXML
    public void goBack() {
        HelloApplication.changeScene("welcomePage");
    }
}
