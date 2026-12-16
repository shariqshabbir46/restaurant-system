public class Bill {
    private int billID;
    private int orderID;
    private double subtotal;
    private double discountPercent;
    private double discountAmount;
    private double tax;
    private double service;
    private double total;
    private String status;

    public Bill(int billID, int orderID, double orderAmount) {
        this(billID, orderID, orderAmount, 0);
    }

    // Discount comes off the subtotal first, then tax and service
    // charge apply to the discounted amount.
    public Bill(int billID, int orderID, double orderAmount, double discountPercent) {
        this.billID = billID;
        this.orderID = orderID;
        this.subtotal = orderAmount;
        this.discountPercent = discountPercent;
        this.discountAmount = subtotal * discountPercent / 100;
        double discountedSubtotal = subtotal - discountAmount;
        this.tax = discountedSubtotal * 0.17;
        this.service = discountedSubtotal * 0.10;
        this.total = discountedSubtotal + tax + service;
        this.status = "Pending";
    }

    public int getBillID() { return billID; }
    public int getOrderID() { return orderID; }
    public double getSubtotal() { return subtotal; }
    public double getDiscountPercent() { return discountPercent; }
    public double getDiscountAmount() { return discountAmount; }
    public double getTaxAmount() { return tax; }
    public double getServiceCharge() { return service; }
    public double getTotalBill() { return total; }
    public String getBillStatus() { return status; }

    public void markAsPaid() {
        this.status = "Paid";
        System.out.println("Bill #" + billID + " marked as PAID");
    }

    public void displayBill() {
        System.out.println("\n--- BILL RECEIPT ---");
        System.out.println("Bill ID: " + billID + " | Order ID: " + orderID);
        System.out.println("Subtotal: Rs. " + subtotal);
        if (discountPercent > 0) {
            System.out.println("Discount (" + discountPercent + "%): -Rs. " + discountAmount);
        }
        System.out.println("Tax (17%): Rs. " + tax);
        System.out.println("Service (10%): Rs. " + service);
        System.out.println("TOTAL: Rs. " + total);
        System.out.println("Status: " + status);
        System.out.println("--------------------\n");
    }
}