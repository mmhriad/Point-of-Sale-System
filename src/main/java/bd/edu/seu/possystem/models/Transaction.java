package bd.edu.seu.possystem.models;

import java.time.LocalDateTime;

public class Transaction {
    private int serialNumber;
    private String type; // "Sale" or "Purchase"
    private String description;
    private int quantity;
    private double amount;
    private LocalDateTime date;

    public Transaction(int serialNumber, String type, String description, int quantity, double amount, LocalDateTime date) {
        this.serialNumber = serialNumber;
        this.type = type;
        this.description = description;
        this.quantity = quantity;
        this.amount = amount;
        this.date = date;
    }

    public int getSerialNumber() { return serialNumber; }
    public void setSerialNumber(int serialNumber) { this.serialNumber = serialNumber; }
    public String getType() { return type; }
    public String getDescription() { return description; }
    public int getQuantity() { return quantity; }
    public double getAmount() { return amount; }
    public LocalDateTime getDate() { return date; }
}
