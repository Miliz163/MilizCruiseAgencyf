import java.util.Scanner;

public class Customer {
    String name;
    int age;
    String contact;

    public void enterDetails(Scanner kn) {
        System.out.print("Enter your name: ");
        name = kn.nextLine();
        System.out.print("Enter your age: ");
        age = kn.nextInt();
        kn.nextLine();
        System.out.print("Enter your contact number: ");
        contact = kn.nextLine();
    }

    public void display() {
        System.out.println("Name: " + name + " | Age: " + age + " | Contact: " + contact);
    }
}