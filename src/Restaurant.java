import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;

public class Restaurant {
    private ArrayList<Customer> customers;
    private ArrayList<MenuItem> menu;
    private ArrayList<Waiter> waiters;
    private ArrayList<Chef> chefs;
    private ArrayList<Order> orders;
    private ArrayList<Bill> bills;
    private HashMap<Integer, Order> orderMap;
    private HashMap<Integer, Bill> billMap;

    private int orderCount;
    private int billCount;

    public Restaurant() {
        this.customers = new ArrayList<>();
        this.menu = new ArrayList<>();
        this.waiters = new ArrayList<>();
        this.chefs = new ArrayList<>();
        this.orders = new ArrayList<>();
        this.bills = new ArrayList<>();
        this.orderMap = new HashMap<>();
        this.billMap = new HashMap<>();
        this.orderCount = 1;
        this.billCount = 1;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
        System.out.println("Item '" + item.getItemName() + "' added.");
    }

    public void displayMenu() {
        System.out.println("\n--- MENU ---");
        for (MenuItem item : menu) {
            item.displayItem();
        }
        System.out.println("------------\n");
    }

    // Searches menu items by name. The search is partial and
    // case-insensitive, so "bir", "BIRYANI" and "chai" all match.
    public void searchMenuItemByName(String keyword) {
        String search = keyword.trim().toLowerCase();
        boolean found = false;

        System.out.println("\n--- SEARCH RESULTS ---");
        for (MenuItem item : menu) {
            if (item.getItemName().toLowerCase().contains(search)) {
                item.displayItem();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No menu item found for: " + keyword);
        }
        System.out.println("----------------------\n");
    }

    // Shows the menu cheapest first. A copy of the list is sorted, so
    // the original menu order does not change.
    public void displayMenuSortedByPrice() {
        ArrayList<MenuItem> sorted = new ArrayList<>(menu);
        sorted.sort(Comparator.comparingDouble(MenuItem::getItemPrice));

        System.out.println("\n--- MENU (LOW TO HIGH PRICE) ---");
        for (MenuItem item : sorted) {
            item.displayItem();
        }
        System.out.println("--------------------------------\n");
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer '" + customer.getCustomerName() + "' added.");
    }

    public Customer findCustomerByID(int id) {
        for (Customer c : customers) {
            if (c.getCustomerID() == id) {
                return c;
            }
        }
        return null;
    }

    public void addWaiter(Waiter waiter) {
        waiters.add(waiter);
        System.out.println("Waiter '" + waiter.getName() + "' added.");
    }

    public void addChef(Chef chef) {
        chefs.add(chef);
        System.out.println("Chef '" + chef.getName() + "' added.");
    }

    public Waiter getAvailableWaiter() {
        if (!waiters.isEmpty()) {
            return waiters.get(0);
        }
        return null;
    }

    public Chef getAvailableChef() {
        if (!chefs.isEmpty()) {
            return chefs.get(0);
        }
        return null;
    }

    public void placeOrder(int custId, ArrayList<Integer> itemIDs) {
        Customer c = findCustomerByID(custId);
        if (c == null) {
            System.out.println("Customer not found!");
            return;
        }

        Waiter w = getAvailableWaiter();
        if (w == null) {
            System.out.println("No waiter available!");
            return;
        }

        Order order = new Order(orderCount, custId, w);
        
        for (int id : itemIDs) {
            MenuItem item = findMenuItemByID(id);
            if (item != null) {
                order.addItem(item);
            } else {
                System.out.println("Item ID " + id + " not found!");
            }
        }

        // Do not save an order with no valid items.
        if (order.getItems().isEmpty()) {
            System.out.println("Order not placed: no valid items were selected.");
            return;
        }

        orders.add(order);
        orderMap.put(orderCount, order);
        orderCount++;
        order.displayOrder();
    }

    private MenuItem findMenuItemByID(int id) {
        for (MenuItem item : menu) {
            if (item.getItemID() == id) {
                return item;
            }
        }
        return null;
    }

    public void updateOrderStatus(int id, String status) {
        Order order = orderMap.get(id);
        if (order != null) {
            order.updateStatus(status);
        } else {
            System.out.println("Order not found!");
        }
    }

    public void generateBill(int id, double discountPercent) {
        Order order = orderMap.get(id);
        if (order == null) {
            System.out.println("Order not found!");
            return;
        }

        Bill bill = new Bill(billCount, id, order.getTotalAmount(), discountPercent);
        bills.add(bill);
        billMap.put(billCount, bill);
        billCount++;
        bill.displayBill();
    }

    public void payBill(int id) {
        Bill bill = billMap.get(id);
        if (bill != null) {
            bill.markAsPaid();
        } else {
            System.out.println("Bill not found!");
        }
    }

    public void displayAllOrders() {
        System.out.println("\n--- ALL ORDERS ---");
        if (orders.isEmpty()) {
            System.out.println("No orders placed yet.");
            System.out.println("------------------\n");
            return;
        }
        for (Order o : orders) {
            o.displayOrder();
        }
        System.out.println("------------------\n");
    }

    // Shows all orders placed by one customer, with their total spent.
    public void displayCustomerOrderHistory(int customerID) {
        Customer customer = findCustomerByID(customerID);
        if (customer == null) {
            System.out.println("Customer not found!");
            return;
        }

        System.out.println("\n--- ORDER HISTORY: " + customer.getCustomerName() + " ---");
        boolean found = false;
        double totalSpent = 0;
        for (Order order : orders) {
            if (order.getCustomerID() == customerID) {
                order.displayOrder();
                totalSpent += order.getTotalAmount();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No orders found for this customer.");
        } else {
            System.out.println("Total spent: Rs. " + totalSpent);
        }
        System.out.println("--------------------------------\n");
    }

    public void displayAllBills() {
        System.out.println("\n--- ALL BILLS ---");
        for (Bill b : bills) {
            b.displayBill();
        }
        System.out.println("-----------------\n");
    }

    public void demonstrateStaffDuties() {
        System.out.println("\n--- STAFF DUTIES ---");
        for (Waiter w : waiters) {
            w.performDuty();
        }
        for (Chef c : chefs) {
            c.performDuty();
        }
        System.out.println("--------------------\n");
    }
}