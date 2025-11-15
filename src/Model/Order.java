package Model;

import java.util.LinkedList;

public class Order {
    private int orderId;
    private int customerId;
    private LinkedList<MenuItem> items;

    public Order(int orderId, int customerId) {
        this.orderId = orderId;
        this.customerId = customerId;
        this.items = items;
    }

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public LinkedList<MenuItem> getItems() {
        return items;
    }

    public void setItems(LinkedList<MenuItem> items) {
        this.items = items;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", customerId=" + customerId +
                ", items=" + items +
                '}';
    }
}
