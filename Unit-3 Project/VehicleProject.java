import java.util.*;

public class VehicleProject{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Vehicle:");
        System.out.println("1. Car");
        System.out.println("2. Bike");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            System.out.print("Enter Car Brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter Speed: ");
            int speed = sc.nextInt();

            System.out.print("Enter Number of Seats: ");
            int seats = sc.nextInt();

            Car car = new Car(brand, speed, seats);

            System.out.print("Enter Rental Hours: ");
            int hours = sc.nextInt();

            car.displayCarInfo();
            System.out.println("Rent: " + car.calculateRent(hours));

        } 
        else if (choice == 2) {

            System.out.print("Enter Bike Brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter Speed: ");
            int speed = sc.nextInt();

            System.out.print("Has Gear (true/false): ");
            boolean hasGear = sc.nextBoolean();

            Bike bike = new Bike(brand, speed, hasGear);

            System.out.print("Enter Rental Hours: ");
            int hours = sc.nextInt();

            bike.displayBikeInfo();
            System.out.println("Rent: " + bike.calculateRent(hours));
        } 
        else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}

class Vehicle {
    protected String brand;
    protected int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed + " km/h");
    }

    public double calculateRent(int hours) {
        return hours * 50;
    }

    public double calculateRent(int hours, double ratePerHour) {
        return hours * ratePerHour;
    }
}

class Car extends Vehicle {
    private int seats;

    public Car(String brand, int speed, int seats) {
        super(brand, speed);
        this.seats = seats;
    }

    public void displayCarInfo() {
        displayInfo();
        System.out.println("Seats: " + seats);
    }
}

class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    public void displayBikeInfo() {
        displayInfo();
        System.out.println("Has Gear: " + hasGear);
    }
}


