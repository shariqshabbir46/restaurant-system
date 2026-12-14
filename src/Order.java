import java.util.ArrayList;

public class Order {
    private int id;
    private int custId;
    private ArrayList<MenuItem> items;
    private String status;
    private Waiter waiter;
    private double total;

    public Order(int id, int custId, Waiter waiter) {
        this.id = id;
        this.custId = custId;
        this.items = new ArrayList<>();
        this.status = "Placed";
        this.waiter = waiter;
        this.total = 0;
    }

    public int getOrderID() { return id; }
    public int getCustomerID() { return custId; }
    public String getOrderStatus() { return status; }
    public ArrayList<MenuItem> getItems() { return items; }
    public Waiter getAssignedWaiter() { return waiter; }
    public double getTotalAmount() { return total; }

    public void addItem(MenuItem item) {
        items.add(item);
        total += item.getItemPrice();
        System.out.println(item.getItemName() + " added to Order #" + id);
    }

    public void updateStatus(String newStatus) {
        if (newStatus.equals("Placed") || newStatus.equals("Preparing") || 
            newStatus.equals("Ready") || newStatus.equals("Completed")) {
            this.status = newStatus;
            System.out.println("Order #" + id + " status updated to: " + newStatus);
        } else {
            System.out.println("Invalid status!");
        }
    }

    public void displayOrder() {
        System.out.println("\n--- Order Details ---");
        System.out.println("Order ID: " + id + " | Customer ID: " + custId);
        System.out.println("Status: " + status + " | Waiter: " + waiter.getName());
        System.out.println("Items:");
        
        for (MenuItem item : items) {
            System.out.println("- " + item.getItemName() + ": Rs. " + item.getItemPrice());
        }
        
        System.out.println("Total: Rs. " + total);
        System.out.println("---------------------\n");
    }
}