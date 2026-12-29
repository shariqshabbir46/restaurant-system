# Restaurant System

A console-based restaurant management system written in Java, built as an Object-Oriented Programming project while studying BS Software Engineering at Iqra University.

## Features

- View the restaurant menu with prices and categories
- Search menu items by name (partial and case-insensitive)
- View the menu sorted by price, cheapest first
- Place an order for a customer by selecting menu items
- Update an order's status (Placed, Preparing, Ready, Completed)
- Generate a bill for an order, with an optional discount percentage, tax and service charge
- Pay a bill and track its status
- View all orders, all bills, and a single customer's order history
- Show staff duties for waiters and chefs
- Input validation, so typing text instead of a number asks again instead of crashing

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

## Sample Run

Viewing the menu, placing an order, and generating a bill with a 10% discount:

```text
=== RESTAURANT SYSTEM ===
1. View Menu
2. Place Order
3. Update Order Status
4. Generate Bill
5. Pay Bill
6. View All Orders
7. View All Bills
8. Show Staff Duties
9. Search Menu Item
10. View Menu Sorted by Price
11. View Customer Order History
12. Exit

Select option (1-12): 1

--- MENU ---
ID: 1 | Biryani (Main Course) - Rs. 350.0
ID: 2 | Karahi (Main Course) - Rs. 2000.0
ID: 3 | Haleem (Main Course) - Rs. 400.0
ID: 4 | Chai (Drinks) - Rs. 90.0
ID: 5 | Gulab Jamun (Dessert) - Rs. 150.0
------------

Select option (1-12): 2

--- PLACE ORDER ---
Enter Customer ID: 1
Enter item IDs (0 to finish):
Item ID: 1
Item ID: 4
Item ID: 0

--- Order Details ---
Order ID: 1 | Customer ID: 1
Status: Placed | Waiter: Talha Khan
Items:
- Biryani: Rs. 350.0
- Chai: Rs. 90.0
Total: Rs. 440.0
---------------------

Select option (1-12): 4

--- GENERATE BILL ---
Enter Order ID: 1
Enter discount % (0 for none, max 50): 10

--- BILL RECEIPT ---
Bill ID: 1 | Order ID: 1
Subtotal: Rs. 440.0
Discount (10.0%): -Rs. 44.0
Tax (17%): Rs. 67.32
Service (10%): Rs. 39.6
TOTAL: Rs. 502.92
Status: Pending
--------------------
```
