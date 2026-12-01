package bd.edu.seu.possystem.models;

import java.time.LocalDateTime;

public class Purchase {
    private String id;
    private String productName;
    private int quantity;
    private double unitPrice;
    private LocalDateTime purchaseDate;

    public Purchase() {}

    public Purchase(String id, String productName, int quantity, double unitPrice, LocalDateTime purchaseDate) {
        this.id = id;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.purchaseDate = purchaseDate;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public LocalDateTime getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDateTime purchaseDate) { this.purchaseDate = purchaseDate; }
}
