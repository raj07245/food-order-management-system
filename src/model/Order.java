package model;

public class Order {
    private String orderId;
    private User user;
    private int quantity;
    private double totalAmount;
    private String status;

    public Order(String orderId, User user, MenuItem selectedItem, int quantity, double totalAmount, String status) {
        this.orderId = orderId;
        this.user = user;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public String getOrderId() {
        return orderId;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }
}

