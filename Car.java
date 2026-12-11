public class Car {
    private int id;
    private String brand;
    private String model;
    private double rentPerDay;
    private boolean available;

    public Car(int id, String brand, String model, double rentPerDay) {
        this(id, brand, model, rentPerDay, true);
    }

    public Car(int id, String brand, String model, double rentPerDay, boolean available) {
        this.id = id;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public double getRentPerDay() {
        return rentPerDay;
    }

    public boolean isAvailable() {
        return available;
    }

    public double calculateRent(int days) {
        return rentPerDay * days;
    }

    public void showDetails() {
        System.out.println("\nID: " + id);
        System.out.println("Car: " + brand + " " + model);
        System.out.println("Rent per day: Rs. " + rentPerDay);
        System.out.println("Status: " + (available ? "Available" : "Rented"));
    }
}
