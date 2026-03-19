public class TravelPackage {
    String name;
    String food;
    String beverage;
    int price;

    public void setPackage(String name, String food, String beverage, int price) {
        this.name = name;
        this.food = food;
        this.beverage = beverage;
        this.price = price;
    }

    public void display() {
        System.out.println("Package: " + name );
        System.out.println("Food: " + food );
        System.out.println("Drink: " + beverage );
        System.out.println("Price: $" + price );
    }
}