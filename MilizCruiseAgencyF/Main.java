import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner kn = new Scanner(System.in);

        System.out.println("Welcome to Miliz Cruise Agency!");

        // Customer input
        Customer customer = new Customer();
        System.out.println("\n--- CUSTOMER DETAILS ---");
        customer.enterDetails(kn);

        // Cruise selection
        System.out.println("\nChoose Cruise Destination:");
        System.out.println("1. Japan");
        System.out.println("2. Korea");
        System.out.println("3. Hawaii");
        System.out.print("Choice: ");
        int cruiseChoice = kn.nextInt();
        kn.nextLine(); // consume newline

        Cruise cruise = new Cruise();
        String dest = "";
        if (cruiseChoice == 1) {
            dest = "Japan";
        } else if (cruiseChoice == 2) {
            dest = "Korea";
        } else if (cruiseChoice == 3) {
            dest = "Hawaii";
        } else {
            dest = "Unknown";
        }
        cruise.setCruise("Ocean Queen", dest);

        // Package selection
        System.out.println("\nChoose Travel Package:");
        System.out.println("1. Basic ($100)");
        System.out.println("2. Premium ($200)");
        System.out.print("Choice: ");
        int pkgChoice = kn.nextInt();
        kn.nextLine();

        TravelPackage tp = new TravelPackage();
        if (pkgChoice == 1) {
            tp.setPackage("Basic", "Buffet Meals", "Water & Juice", 100);
        } else if (pkgChoice == 2) {
            tp.setPackage("Premium", "Unlimited Fine Dining", "Alcohol & Cocktails", 200);
        } else {
            tp.setPackage("No Package", "None", "None", 0); // default if invalid choice
        }

        // Booking
        Booking booking = new Booking();
        booking.createBooking(customer, cruise, tp);
        booking.displayBooking();

        // Payment
        System.out.println("\n--- PAYMENT ---");
        System.out.print("Enter payment amount: $");
        int pay = kn.nextInt();
        if (pay >= tp.price) {
            System.out.println("Payment successful! Change: $" + (pay - tp.price));
            booking.printTicket();
        } else {
            System.out.println("Insufficient payment. Booking failed.");
        }

        kn.close();
    }
}