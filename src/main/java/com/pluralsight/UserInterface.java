package com.pluralsight;

import com.pluralsight.models.*;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner = new Scanner(System.in);
    private Order order;

    // ===== HOME SCREEN =====
    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== Welcome to TACO-licious =====");
            System.out.println("1) New Order");
            System.out.println("0) Exit");

            int choice = askInt("Choose an option: ");

            switch (choice) {
                case 1:
                    order = new Order();
                    orderScreen();
                    break;
                case 0:
                    System.out.println("Gracias! Goodbye.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    // ===== ORDER SCREEN =====
    private void orderScreen() {
        boolean ordering = true;

        while (ordering) {
            showOrder();
            System.out.println("\n----- Order Screen -----");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");

            int choice = askInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addTaco();
                    break;
                case 2:
                    addDrink();
                    break;
                case 3:
                    addChips();
                    break;
                case 4:
                    if (checkout()) {
                        ordering = false;
                    }
                    break;
                case 0:
                    order = null;
                    System.out.println("Order cancelled.");
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }

    // shows what's in the order so far (newest item last)
    private void showOrder() {
        System.out.println("\n----- Your Order -----");
        if (order.getItems().isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        for (OrderItem item : order.getItems()) {
            System.out.print(item.getDescription());
        }
        System.out.printf("Total: $%.2f%n", order.getTotal());
    }

    // ===== ADD TACO =====
    private void addTaco() {
        String shell = pickOne("Select your shell:",
                new String[]{"corn", "flour", "hard shell", "bowl"});
        String size = pickOne("Taco size:",
                new String[]{"Single", "3-Taco", "Burrito"});

        Taco taco = new Taco(size, shell);

        addToppings(taco, "Meat:",
                new String[]{"carne asada", "al pastor", "carnitas", "pollo", "chorizo", "pescado"},
                "meat");
        addToppings(taco, "Cheese:",
                new String[]{"queso fresco", "oaxaca", "cotija", "cheddar"},
                "cheese");
        addToppings(taco, "Other toppings:",
                new String[]{"lettuce", "cilantro", "onions", "tomatoes", "jalapenos",
                        "radishes", "pico de gallo", "guacamole", "corn"},
                "regular");
        addToppings(taco, "Select sauces:",
                new String[]{"salsa verde", "salsa roja", "chipotle", "habanero", "extra hot"},
                "regular");
        addToppings(taco, "Sides:",
                new String[]{"lime wedges", "crema"},
                "regular");

        boolean covered = askYesNo("Would you like it covered in salsa and queso? (y/n): ");
        taco.setCovered(covered);

        order.addItem(taco);
        System.out.println("\nTaco added!");
    }

    // lets the user add as many toppings from one list as they want
    private void addToppings(Taco taco, String title, String[] options, String type) {
        while (true) {
            System.out.println("\n" + title + " (0 = done)");
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ") " + options[i]);
            }

            int choice = askInt("Choose: ");
            if (choice == 0) {
                break;
            }
            if (choice < 1 || choice > options.length) {
                System.out.println("Invalid choice, try again.");
                continue;
            }

            String name = options[choice - 1];
            boolean extra = askYesNo("Extra " + name + "? (y/n): ");

            Topping topping;
            if (type.equals("meat")) {
                topping = new Meat(name, extra);
            } else if (type.equals("cheese")) {
                topping = new Cheese(name, extra);
            } else {
                topping = new RegularTopping(name, extra);
            }

            taco.addTopping(topping);
            System.out.println(name + " added.");
        }
    }

    // ===== ADD DRINK =====
    private void addDrink() {
        String size = pickOne("Drink size:",
                new String[]{"Small", "Medium", "Large"});
        String flavor = pickOne("Drink flavor:",
                new String[]{"horchata", "jamaica", "tamarindo", "Mexican Coke", "water"});

        order.addItem(new Drink(size, flavor));
        System.out.println("Drink added!");
    }

    // ===== ADD CHIPS & SALSA =====
    private void addChips() {
        String salsa = pickOne("Salsa type:",
                new String[]{"salsa verde", "salsa roja", "chipotle", "habanero"});

        order.addItem(new ChipsAndSalsa(salsa));
        System.out.println("Chips & Salsa added!");
    }

    // ===== CHECKOUT =====
    // returns true when we should leave the order screen
    private boolean checkout() {
        if (!order.isValid()) {
            System.out.println("\nYour order is empty. Add a taco, drink, or chips first.");
            return false;
        }

        System.out.println("\n===== CHECKOUT =====");
        for (OrderItem item : order.getItems()) {
            System.out.print(item.getDescription());
        }
        System.out.printf("TOTAL: $%.2f%n", order.getTotal());

        System.out.println("\n1) Confirm");
        System.out.println("0) Cancel");
        int choice = askInt("Choose an option: ");

        switch (choice) {
            case 1:
                String fileName = ReceiptWriter.saveReceipt(order);
                if (fileName != null) {
                    System.out.println("Order confirmed! Receipt saved: receipts/" + fileName);
                }
                order = null;
                return true;
            case 0:
                order = null;
                System.out.println("Order cancelled.");
                return true;
            default:
                System.out.println("Invalid choice, back to your order.");
                return false;
        }
    }

    // ===== HELPERS =====
    // shows a numbered list and returns the option the user picked
    private String pickOne(String title, String[] options) {
        System.out.println("\n" + title);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ") " + options[i]);
        }
        while (true) {
            int choice = askInt("Choose: ");
            if (choice >= 1 && choice <= options.length) {
                return options[choice - 1];
            }
            System.out.println("Invalid choice, try again.");
        }
    }

    // keeps asking until the user types a number
    private int askInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    // keeps asking until the user types y or n
    private boolean askYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            System.out.println("Please type y or n.");
        }
    }
}