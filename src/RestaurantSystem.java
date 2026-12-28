import java.util.ArrayList; 
import java.util.Scanner;

public class RestaurantSystem {
    private Restaurant rest;
    private Scanner sc;

    public RestaurantSystem() {
        this.rest = new Restaurant();
        this.sc = new Scanner(System.in);
    }

    public void initializeSampleData() {
        rest.addMenuItem(new MenuItem(1, "Biryani", 350, "Main Course"));
        rest.addMenuItem(new MenuItem(2, "Karahi", 2000, "Main Course"));
        rest.addMenuItem(new MenuItem(3, "Haleem", 400, "Main Course"));
        rest.addMenuItem(new MenuItem(4, "Chai", 90, "Drinks"));
        rest.addMenuItem(new MenuItem(5, "Gulab Jamun", 150, "Dessert"));

        rest.addCustomer(new Customer(1, "Shariq Shabbir", "03001234567"));
        rest.addCustomer(new Customer(2, "Ameer Hamza", "03009876543"));
        rest.addCustomer(new Customer(3, "Armish Hussain", "03005555555"));

        rest.addWaiter(new Waiter(101, "Talha Khan", "Service", 4));
        rest.addWaiter(new Waiter(102, "Aliyan Ahmed", "Service", 3));

        rest.addChef(new Chef(201, "Chef Ramish", "Kitchen", "Pakistani"));
        rest.addChef(new Chef(202, "Chef Qureshi", "Kitchen", "Desserts"));
    }

    public void displayMainMenu() {
        System.out.println("\n=== RESTAURANT SYSTEM ===");
        System.out.println("1. View Menu");
        System.out.println("2. Place Order");
        System.out.println("3. Update Order Status");
        System.out.println("4. Generate Bill");
        System.out.println("5. Pay Bill");
        System.out.println("6. View All Orders");
        System.out.println("7. View All Bills");
        System.out.println("8. Show Staff Duties");
        System.out.println("9. Search Menu Item");
        System.out.println("10. View Menu Sorted by Price");
        System.out.println("11. View Customer Order History");
        System.out.println("12. Exit");
    }

    // Reads a whole number from the user. If the user types text or a
    // decimal instead, it asks again instead of crashing the program.
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                return sc.nextInt();
            }
            System.out.println("Invalid input! Please enter a number.");
            sc.next(); // discard the invalid input
        }
    }

    public void handlePlaceOrder() {
        System.out.println("\n--- PLACE ORDER ---");
        int cId = readInt("Enter Customer ID: ");

        ArrayList<Integer> itemIds = new ArrayList<>();
        System.out.println("Enter item IDs (0 to finish): ");

        while (true) {
            int itemId = readInt("Item ID: ");
            if (itemId == 0) {
                break;
            }
            itemIds.add(itemId);
        }
        
        if (!itemIds.isEmpty()) {
            rest.placeOrder(cId, itemIds);
        } else {
            System.out.println("No items selected!");
        }
    }

    public void handleUpdateOrderStatus() {
        System.out.println("\n--- UPDATE ORDER STATUS ---");
        int oId = readInt("Enter Order ID: ");
        sc.nextLine();
        
        System.out.println("Options: Placed, Preparing, Ready, Completed");
        System.out.print("Enter new status: ");
        String status = sc.nextLine();
        
        rest.updateOrderStatus(oId, status);
    }

    public void handleSearchMenuItem() {
        System.out.println("\n--- SEARCH MENU ITEM ---");
        sc.nextLine(); // clear the leftover newline from the menu choice
        System.out.print("Enter item name to search: ");
        String keyword = sc.nextLine();
        rest.searchMenuItemByName(keyword);
    }

    public void handleCustomerOrderHistory() {
        System.out.println("\n--- CUSTOMER ORDER HISTORY ---");
        int cId = readInt("Enter Customer ID: ");
        rest.displayCustomerOrderHistory(cId);
    }

    public void handleGenerateBill() {
        System.out.println("\n--- GENERATE BILL ---");
        int oId = readInt("Enter Order ID: ");
        int discount = readInt("Enter discount % (0 for none, max 50): ");
        if (discount < 0 || discount > 50) {
            System.out.println("Invalid discount! Using 0% instead.");
            discount = 0;
        }
        rest.generateBill(oId, discount);
    }

    public void handlePayBill() {
        System.out.println("\n--- PAY BILL ---");
        int bId = readInt("Enter Bill ID: ");
        rest.payBill(bId);
    }

    public static void main(String[] args) {
        RestaurantSystem obj = new RestaurantSystem();
        obj.initializeSampleData();
        
        boolean loop = true;
        
        while (loop) {
            obj.displayMainMenu();
            int opt = obj.readInt("\nSelect option (1-12): ");
            
            switch (opt) {
                case 1:
                    obj.rest.displayMenu();
                    break;
                case 2:
                    obj.handlePlaceOrder();
                    break;
                case 3:
                    obj.handleUpdateOrderStatus();
                    break;
                case 4:
                    obj.handleGenerateBill();
                    break;
                case 5:
                    obj.handlePayBill();
                    break;
                case 6:
                    obj.rest.displayAllOrders();
                    break;
                case 7:
                    obj.rest.displayAllBills();
                    break;
                case 8:
                    obj.rest.demonstrateStaffDuties();
                    break;
                case 9:
                    obj.handleSearchMenuItem();
                    break;
                case 10:
                    obj.rest.displayMenuSortedByPrice();
                    break;
                case 11:
                    obj.handleCustomerOrderHistory();
                    break;
                case 12:
                    System.out.println("\nThank you!");
                    loop = false;
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
        obj.sc.close();
    }
}