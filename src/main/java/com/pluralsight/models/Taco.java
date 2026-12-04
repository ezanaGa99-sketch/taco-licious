package com.pluralsight.models;

import java.util.ArrayList;

public class Taco implements OrderItem {
    private String size;    // "Single", "3-Taco", "Burrito"
    private String shell;   // corn, flour, hard shell, bowl
    private boolean covered;
    private ArrayList<Topping> toppings;

    public Taco(String size, String shell) {
        this.size = size;
        this.shell = shell;
        this.covered = false;
        this.toppings = new ArrayList<>();
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    // removes the topping at this spot in the list (0 = first)
    public Topping removeTopping(int index) {
        return toppings.remove(index);
    }

    public void setCovered(boolean covered) {
        this.covered = covered;
    }

    public boolean isCovered() {
        return covered;
    }

    public String getSize() {
        return size;
    }

    public String getShell() {
        return shell;
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }

    private double getBasePrice() {
        switch (size) {
            case "Single":
                return 3.50;
            case "3-Taco":
                return 5.00;
            case "Burrito":
                return 8.50;
            default:
                return 0;
        }
    }

    @Override
    public double getPrice() {
        double total = getBasePrice();
        for (Topping topping : toppings) {
            total += topping.getPrice(size);
        }
        return total;
    }

    @Override
    public String getDescription() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s on %s - $%.2f%n", size, shell, getPrice()));
        for (Topping topping : toppings) {
            sb.append("     - ").append(topping).append("\n");
        }
        if (covered) {
            sb.append("     - covered in salsa & queso\n");
        }
        return sb.toString();
    }
}