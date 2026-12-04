package com.pluralsight.models;

public class SuperBurrito extends Taco {

    public SuperBurrito() {
        super("Burrito", "flour");
        addTopping(new Meat("carnitas", false));
        addTopping(new Cheese("cheddar", false));
        addTopping(new RegularTopping("pico de gallo", false));
        addTopping(new RegularTopping("lettuce", false));
        addTopping(new RegularTopping("tomatoes", false));
        setCovered(true);
    }

    @Override
    public String getDescription() {
        return "SIGNATURE: Super Burrito\n" + super.getDescription();
    }
}