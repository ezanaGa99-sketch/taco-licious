package com.pluralsight;

import com.pluralsight.models.*;

public class Main {
    public static void main(String[] args) {
        Order order = new Order();

        Taco taco = new Taco("3-Taco", "corn");
        taco.addTopping(new Meat("carne asada", true));   // meat + extra
        taco.addTopping(new Cheese("queso fresco", false));
        taco.addTopping(new RegularTopping("onions", false));
        taco.addTopping(new RegularTopping("salsa verde", false));

        order.addItem(taco);
        order.addItem(new Drink("Medium", "horchata"));
        order.addItem(new ChipsAndSalsa("salsa roja"));

        for (OrderItem item : order.getItems()) {
            System.out.print(item.getDescription());
        }
        System.out.printf("TOTAL: $%.2f%n", order.getTotal());
    }
}