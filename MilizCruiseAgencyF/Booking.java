public class Booking {
    Customer customer;
    Cruise cruise;
    TravelPackage travelPackage;

    public void createBooking(Customer cs, Cruise cr, TravelPackage tp) {
        customer = cs;
        cruise = cr;
        travelPackage = tp;
    }

    public void displayBooking() {
        System.out.println("\n--- BOOKING DETAILS ---");
        customer.display();
        cruise.display();
        travelPackage.display();
    }

    public void printTicket() {
        System.out.println("\n===== MILIZ CRUISE TICKET =====");
        customer.display();
        cruise.display();
        travelPackage.display();
        System.out.println("Total Paid: $" + travelPackage.price);
        System.out.println("ENJOY YOUR TRIP!");
        System.out.println("===============================\n");
    }
}