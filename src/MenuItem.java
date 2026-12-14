public class MenuItem {
    private int id;
    private String name;
    private double price;
    private String type;

    public MenuItem(int id, String name, double price, String type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public int getItemID() { return id; }
    public String getItemName() { return name; }
    public double getItemPrice() { return price; }
    public String getItemType() { return type; }

    public void displayItem() {
        System.out.println("ID: " + id + " | " + name + " (" + type + ") - Rs. " + price);
    }
}