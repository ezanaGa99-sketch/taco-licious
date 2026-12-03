package com.pluralsight.models;

public class ChipsAndSalsa implements OrderItem {
    private String salsaType;

    public ChipsAndSalsa(String salsaType) {
        this.salsaType = salsaType;
    }

    @Override
    public double getPrice() {
        return 1.50;
    }

    @Override
    public String getDescription() {
        return String.format("Chips & Salsa (%s) - $%.2f%n", salsaType, getPrice());
    }
}