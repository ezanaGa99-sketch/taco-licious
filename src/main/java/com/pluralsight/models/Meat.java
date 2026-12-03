package com.pluralsight.models;

public class Meat extends Topping {

    public Meat(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public double getPrice(String size) {
        double price = 0;
        double extraPrice = 0;

        switch (size) {
            case "Single":
                price = 1.00;
                extraPrice = 0.50;
                break;
            case "3-Taco":
                price = 2.00;
                extraPrice = 1.00;
                break;
            case "Burrito":
                price = 3.00;
                extraPrice = 1.50;
                break;
        }

        if (isExtra()) {
            price += extraPrice;
        }
        return price;
    }
}