package com.pluralsight.models;

public class RegularTopping extends Topping {

    public RegularTopping(String name, boolean extra) {
        super(name, extra);
    }

    @Override
    public double getPrice(String size) {
        return 0; // regular toppings, sauces and sides are included
    }
}