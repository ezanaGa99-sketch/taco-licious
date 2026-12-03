package com.pluralsight.models;

public abstract class Topping {
    private String name;
    private boolean extra;

    public Topping(String name, boolean extra) {
        this.name = name;
        this.extra = extra;
    }

    public String getName() {
        return name;
    }

    public boolean isExtra() {
        return extra;
    }

    // each kind of topping decides its own price
    public abstract double getPrice(String size);

    @Override
    public String toString() {
        if (extra) {
            return name + " (extra)";
        }
        return name;
    }
}