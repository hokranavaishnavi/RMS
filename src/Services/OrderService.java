package Services;

import Model.MenuItem;
import Model.Order;
import exception.AllException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderService {

    private Map<Integer, Order> orders = new HashMap<>();

    public void createOrder(Order order) {
        if (orders.containsKey(order.getOrderId())) {
            throw new AllException.DuplicateEntryException("Order with id " + order.getOrderId() + " already exists.");
        }
        orders.put(order.getOrderId(), order);
    }

    public Order getOrder(int orderId) {
        Order order = orders.get(orderId);
        if (order == null) {
            throw new AllException.ResourceNotFoundException("Order with id " + orderId + " not found.");
        }
        return order;
    }

    public Map<Integer, Order> getAllOrders() {
        return orders;
    }

    public void addItemToOrder(int orderId, MenuItem item) {
        Order order = getOrder(orderId);
        order.getItems().add(item);
    }

    public void removeItemFromOrder(int orderId, MenuItem item) {
        Order order = getOrder(orderId);
        boolean removed = order.getItems().remove(item);
        if (!removed) {
            throw new AllException.ResourceNotFoundException("Item not found in order " + orderId);
        }
    }

    public void cancelOrder(int orderId) {
        if (orders.remove(orderId) == null) {
            throw new AllException.ResourceNotFoundException("Order with id " + orderId + " not found.");
        }
    }
}

