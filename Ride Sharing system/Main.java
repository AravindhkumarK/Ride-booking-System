import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static List<Driver> drivers = new ArrayList<>();
    public static List<Booking> bookings = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);


    
    public static void main(String[] args) {
        System.out.println("Ride Sharing System ");
        drivers.add(new Driver(101, "Rajesh", "chennai"));
        drivers.add(new Driver(102, "ravi", "puducherry"));
        drivers.add(new Driver(103, "Kiran", "cuddalore"));
    

        while (true) {
            System.out.println("1. Book Ride");
            System.out.println("2. View Bookings");
            System.out.println("3. Exit");
            System.out.print(" Enter choice: ");
            int choice = scanner.nextInt(); 

            switch (choice) {
                case 1: 
                    bookRide();
                    break;
                case 2: 
                    viewBookings();
                    break;
                case 3: {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

   
    private static void bookRide() {
        scanner.nextLine(); // Add this to consume leftover newline
        System.out.print("Enter rider name: ");
        String name = scanner.nextLine();
        System.out.print("Enter contact number: ");
        String contact = scanner.nextLine();
        System.out.print("Enter pickup location: ");
        String pickup = scanner.nextLine();
        System.out.print("Enter drop location: ");
        String drop = scanner.nextLine();

        Rider rider = new Rider(name, contact);

        for (Driver driver : drivers) {
            if (driver.isAvailable()) {
                driver.setAvailable(false);
                Booking booking = new Booking(rider, driver, pickup, drop);
                bookings.add(booking);
                System.out.println("Booking successful!");
                System.out.println(booking);
                return;
            }
        }

        System.out.println("Driver not available.");
    }

    private static void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }

        System.out.println("Booking History:");
        for (Booking booking : bookings) {
            System.out.println(" - " + booking);
        }
    }
}
