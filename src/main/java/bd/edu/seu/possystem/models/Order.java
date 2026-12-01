package bd.edu.seu.possystem.models;

import java.time.LocalDateTime;

public class Order {
    private String id;
    private String customerName;
    private double totalAmount;
    private LocalDateTime orderDate;

    private int totalQuantity;

    public Order() {}

    public Order(String id, String customerName, double totalAmount, LocalDateTime orderDate, int totalQuantity) {
        this.id = id;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.orderDate = orderDate;
        this.totalQuantity = totalQuantity;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }
    
    public int getTotalQuantity() { return totalQuantity; }
    public void setTotalQuantity(int totalQuantity) { this.totalQuantity = totalQuantity; }
}
