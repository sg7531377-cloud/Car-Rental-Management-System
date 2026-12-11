import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    private static Scanner input = new Scanner(System.in);
    private static CarDAO carDAO = new CarDAO();
    private static RentalDAO rentalDAO = new RentalDAO();

    public static void main(String[] args) {
        try {
            DBConnection.createTables();
            System.out.println("Database connected successfully.");
        } catch (Exception e) {
            System.out.println("Could not connect to MySQL.");
            System.out.println("Check MySQL is running and DBConnection.java settings are correct.");
            System.out.println("Details: " + e.getMessage());
            return;
        }

        int choice;
        do {
            System.out.println("\n===== DRIVE EASE CAR RENTAL =====");
            System.out.println("1. View all cars");
            System.out.println("2. Add a car");
            System.out.println("3. Rent a car");
            System.out.println("4. Return a car");
            System.out.println("5. View rental records");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = readInt();

            switch (choice) {
                case 1:
                    showCars();
                    break;
                case 2:
                    addCar();
                    break;
                case 3:
                    rentCar();
                    break;
                case 4:
                    returnCar();
                    break;
                case 5:
                    showRentals();
                    break;
                case 6:
                    System.out.println("Thank you for using DriveEase!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);

        input.close();
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a whole number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid amount: ");
            }
        }
    }

    private static void showCars() {
        ArrayList<Car> cars = carDAO.getAllCars();
        if (cars.isEmpty()) {
            System.out.println("No cars found.");
        }
        for (Car car : cars) {
            car.showDetails();
        }
    }

    private static void addCar() {
        System.out.print("Car ID: ");
        int id = readInt();
        System.out.print("Brand: ");
        String brand = input.nextLine();
        System.out.print("Model: ");
        String model = input.nextLine();
        System.out.print("Rent per day: ");
        double price = readDouble();

        Car car = new Car(id, brand, model, price);
        if (carDAO.addCar(car)) {
            System.out.println("Car added successfully.");
        } else {
            System.out.println("Could not add car. Check whether the ID already exists.");
        }
    }

    private static void rentCar() {
        System.out.print("Customer name: ");
        String name = input.nextLine();
        System.out.print("Car ID: ");
        int carId = readInt();
        System.out.print("Number of days: ");
        int days = readInt();

        try {
            Car car = carDAO.findCar(carId);
            if (car == null) {
                throw new IllegalArgumentException("Car ID not found.");
            }
            if (!car.isAvailable()) {
                throw new CarNotAvailableException("This car is already rented.");
            }
            if (days <= 0) {
                throw new IllegalArgumentException("Days must be greater than zero.");
            }

            double total = car.calculateRent(days);
            int rentalId = rentalDAO.addRental(name, carId, days, total);
            if (rentalId > 0) {
                carDAO.updateAvailability(carId, false);
                Rental rental = new Rental(rentalId, name, car, days, total);
                InvoiceWriter.saveInvoice(rental);
                rental.showBill();
                System.out.println("Invoice saved in the invoices folder.");
            }
        } catch (CarNotAvailableException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Rental could not be completed: " + e.getMessage());
        }
    }

    private static void returnCar() {
        System.out.print("Enter rental ID: ");
        int rentalId = readInt();
        try {
            int carId = rentalDAO.returnRental(rentalId);
            if (carId == -1) {
                System.out.println("Active rental not found.");
            } else {
                carDAO.updateAvailability(carId, true);
                System.out.println("Car returned successfully.");
            }
        } catch (Exception e) {
            System.out.println("Return failed: " + e.getMessage());
        }
    }

    private static void showRentals() {
        rentalDAO.showAllRentals();
    }
}
