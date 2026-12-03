package com.pluralsight.models;

import java.util.ArrayList;

public class Order {
    private ArrayList<OrderItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    // rule: 0 tacos is OK only if they bought a drink or chips,
    // so the only invalid order is an empty one
    public boolean isValid() {
        return !items.isEmpty();
    }
}