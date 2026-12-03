package com.pluralsight.models;

public class Cheese extends Topping {

    public Cheese(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public double getPrice(String size) {
        double price = 0;
        double extraPrice = 0;

        switch (size) {
            case "Single":
                price = 0.75;
                extraPrice = 0.30;
                break;
            case "3-Taco":
                price = 1.50;
                extraPrice = 0.60;
                break;
            case "Burrito":
                price = 2.25;
                extraPrice = 0.90;
                break;
        }

        if (isExtra()) {
            price += extraPrice;
        }
        return price;
    }
}