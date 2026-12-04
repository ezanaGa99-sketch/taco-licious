package com.pluralsight.models;

public class StreetTacos extends Taco {

    public StreetTacos() {
        super("3-Taco", "corn");
        addTopping(new Meat("carne asada", false));
        addTopping(new RegularTopping("onions", false));
        addTopping(new RegularTopping("cilantro", false));
        addTopping(new RegularTopping("salsa verde", false));
        addTopping(new RegularTopping("lime wedges", false));
    }

    @Override
    public String getDescription() {
        return "SIGNATURE: Street Tacos\n" + super.getDescription();
    }
}