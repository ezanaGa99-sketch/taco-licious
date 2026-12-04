# 🌮 TACO-licious Point of Sale

A Java console application that replaces TACO-licious's paper ordering system.
Customers can build fully customized tacos and burritos, add drinks and chips & salsa,
review their order with a running total, and get a receipt saved to a file.

Built as Capstone 2 for the Year Up Java Developer program using Object-Oriented Design.

---

## Features

- **Home screen** that loops until the user exits
- **Order screen** that shows the current order (newest item last) and a running total
- **Build a taco**, step by step:
    - 3 sizes: Single Taco, 3-Taco Plate, Burrito
    - 4 shells: corn, flour, hard shell, bowl
    - Meats and cheeses (premium, priced by size)
    - Regular toppings, sauces, and sides (included)
    - Extra meat / extra cheese for an additional charge
    - Option to have it covered in salsa and queso
- **Add drinks** (Small / Medium / Large, multiple flavors)
- **Add chips & salsa** (choose salsa type)
- **Checkout** shows every item, every topping, and the total
- **Empty orders are blocked**: an order with no tacos must include a drink or chips
- **Receipts** are saved to the `receipts/` folder, named by date and time (`yyyyMMdd-HHmmss.txt`)
- **Input validation**: typing letters or invalid numbers asks again instead of crashing
- ⭐ **Bonus: Signature Tacos**: order a ready-made **Street Tacos** or **Super Burrito**, then remove or add toppings before adding it to the order

---

## How to Run

1. Clone the repo:
   ```
   git clone https://github.com/ezanaGa99-sketch/taco-licious.git
   ```
2. Open the project in **IntelliJ IDEA** (it's a Maven project, Java 17)
3. Open `src/main/java/com/pluralsight/Main.java`
4. Click the green ▶ Run button
5. Use the number keys to move through the menus

---

## Class Diagram

<img width="100%" alt="class-diagram" src="https://github.com/user-attachments/assets/33567959-a41c-4842-ad27-9a35fe797529" />


### OOP Concepts Used

- **Interface (`OrderItem`):** Taco, Drink and ChipsAndSalsa all promise to have a price and a description
- **Polymorphism:** `Order` keeps one list of `OrderItem` and totals it without knowing what each item is
- **Abstract class + inheritance (`Topping`):** Meat, Cheese and RegularTopping share a name and an "extra" flag, and each one defines its own price rule
- **Inheritance (`StreetTacos`, `SuperBurrito`):** each signature taco `extends Taco` and starts with its own toppings
- **Composition:** a Taco *has* a list of Toppings, and an Order *has* a list of OrderItems
- **Encapsulation:** all fields are `private`, with getters only where needed
- **Separation of concerns:** models hold data and prices, `UserInterface` handles screens, and `ReceiptWriter` handles files

---

## Pricing

| Item | Single | 3-Taco | Burrito |
|---|---|---|---|
| Shell (base) | $3.50 | $5.00 | $8.50 |
| Meat | $1.00 | $2.00 | $3.00 |
| Extra meat | $0.50 | $1.00 | $1.50 |
| Cheese | $0.75 | $1.50 | $2.25 |
| Extra cheese | $0.30 | $0.60 | $0.90 |
| Regular toppings, sauces, sides | Included | Included | Included |

| Other | Small | Medium | Large |
|---|---|---|---|
| Drinks | $2.00 | $2.50 | $3.00 |
| Chips & Salsa | $1.50 | | |

---

## ⭐ Bonus: Signature Tacos

| Signature | Size / Shell | Toppings |
|---|---|---|
| **Street Tacos** | 3-Taco, corn | carne asada, onions, cilantro, salsa verde, lime wedges |
| **Super Burrito** | Burrito, flour | carnitas, cheddar, pico de gallo, lettuce, tomatoes, covered |

Each signature is a class that `extends Taco`. Its constructor calls `super(size, shell)`
and adds its own toppings, so all the pricing logic is reused from `Taco`:

```java
public class StreetTacos extends Taco {
    public StreetTacos() {
        super("3-Taco", "corn");
        addTopping(new Meat("carne asada", false));
        addTopping(new RegularTopping("onions", false));
        addTopping(new RegularTopping("cilantro", false));
        addTopping(new RegularTopping("salsa verde", false));
        addTopping(new RegularTopping("lime wedges", false));
    }
}
```

Before adding it to the order, the customer can **remove toppings**, **add more**, or change **covered**.

---

## Interesting Piece of Code

`Taco.getPrice()` doesn't need to know what kind of topping it has.
Each topping prices itself based on the taco's size:

```java
@Override
public double getPrice() {
    double total = getBasePrice();
    for (Topping topping : toppings) {
        total += topping.getPrice(size);
    }
    return total;
}
```

Meat returns $1 to $3, Cheese returns $0.75 to $2.25, and regular toppings return $0.
Adding a new topping type later only means writing one new class. `Taco` never has to change.
