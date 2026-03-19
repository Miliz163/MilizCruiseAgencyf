public class Cruise {
    String ship;
    String destination;

    public void setCruise(String ship, String destination) {
        this.ship = ship;
        this.destination = destination;
    }

    public void display() {
        System.out.println("Cruise: " + ship + " | Destination: " + destination);
    }
}