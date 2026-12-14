public class Customer {
    private int id;
    private String name;
    private String phone;

    public Customer(int id, String name, String phone) {
        this.id = id;
        this.name = name;
        this.phone = phone;
    }

    public int getCustomerID() { return id; }
    public String getCustomerName() { return name; }
    public String getPhoneNumber() { return phone; }

    public void setPhoneNumber(String phone) {
        this.phone = phone;
    }

    public void displayCustomer() {
        System.out.println("ID: " + id + " | Name: " + name + " | Phone: " + phone);
    }
}