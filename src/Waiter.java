public class Waiter extends Staff {
    private int tables;

    public Waiter(int id, String name, String dept, int tables) {
        super(id, name, dept);
        this.tables = tables;
    }

    public int getTablesAssigned() { return tables; }
    public void setTablesAssigned(int tables) { this.tables = tables; }

    @Override
    public void performDuty() {
        System.out.println("Waiter " + name + " is taking orders at " + tables + " tables.");
    }

    public void serveFood(Customer customer, MenuItem item) {
        System.out.println("Waiter " + name + " is serving " + item.getItemName() + " to Customer " + customer.getCustomerName());
    }

    public void displayWaiter() {
        displayStaff();
        System.out.println("Tables Assigned: " + tables);
    }
}