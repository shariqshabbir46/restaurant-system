# Restaurant System

A console-based restaurant management system written in Java, built as an Object-Oriented Programming project while studying BS Software Engineering at Iqra University.

## Features

- View the restaurant menu with prices and categories
- Place an order for a customer by selecting menu items
- Update an order's status (Placed, Preparing, Ready, Completed)
- Generate a bill for an order, including tax and service charge
- Pay a bill and track its status
- View all orders and all bills
- Show staff duties for waiters and chefs

## OOP Concepts Used

- **Encapsulation** — private fields with getters and setters in classes such as `Customer`, `MenuItem` and `Bill`
- **Inheritance** — `Chef` and `Waiter` extend the `Staff` class
- **Polymorphism** — each staff type overrides `performDuty()` with its own behaviour
- **Collections** — `ArrayList` for customers, menu, orders and bills; `HashMap` for quick lookup of orders and bills by ID
- **Class relationships** — an `Order` holds a list of `MenuItem` objects and an assigned `Waiter`; a `Bill` is generated from an `Order`

## Project Structure

```text
src/
  RestaurantSystem.java   Main class with the console menu
  Restaurant.java         Core logic: menu, customers, orders, bills
  MenuItem.java           A single menu item
  Customer.java           Customer details
  Order.java              An order and its items
  Bill.java               Bill calculation with tax and service charge
  Staff.java              Base class for staff members
  Waiter.java             Waiter, extends Staff
  Chef.java               Chef, extends Staff
```

## How to Run

You need a JDK installed. From the project folder:

```bash
javac -d out src/*.java
java -cp out RestaurantSystem
```

Or open the project in Eclipse or IntelliJ IDEA and run `RestaurantSystem.java`.
