public class Rental {
    private int rentalId;
    private String customerName;
    private Car car;
    private int days;
    private double total;

    public Rental(int rentalId, String customerName, Car car, int days, double total) {
        this.rentalId = rentalId;
        this.customerName = customerName;
        this.car = car;
        this.days = days;
        this.total = total;
    }

    public String makeInvoiceText() {
        return "========== DRIVE EASE INVOICE ==========\n"
                + "Rental ID: " + rentalId + "\n"
                + "Customer: " + customerName + "\n"
                + "Car: " + car.getBrand() + " " + car.getModel() + "\n"
                + "Rental days: " + days + "\n"
                + "Total amount: Rs. " + total + "\n"
                + "========================================\n";
    }

    public void showBill() {
        System.out.println(makeInvoiceText());
    }
}
