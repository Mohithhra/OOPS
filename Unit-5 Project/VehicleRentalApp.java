import java.util.Scanner;

public class VehicleRentalApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter vehicle type (car/bike): ");
        String type = sc.nextLine();

        Vehicle v = VehicleFactory.getVehicle(type);

        if (v != null) {
            v.bookingRide();
            v.drive();
            v.payment();
        } else {
            System.out.println("Invalid vehicle type!");
        }

        sc.close();
    }
}

interface Vehicle {
    void bookingRide();
    void drive();
    void payment();
}

class Car implements Vehicle {

    public void bookingRide() {
        System.out.println("Car booked");
    }

    public void drive() {
        System.out.println("Driving car");
    }

    public void payment() {
        System.out.println("Car payment done");
    }
}

class Bike implements Vehicle {

    public void bookingRide() {
        System.out.println("Bike booked");
    }

    public void drive() {
        System.out.println("Riding bike");
    }

    public void payment() {
        System.out.println("Bike payment done");
    }
}

class VehicleFactory {

    public static Vehicle getVehicle(String type) {

        if (type.equalsIgnoreCase("car")) {
            return new Car();
        } 
        else if (type.equalsIgnoreCase("bike")) {
            return new Bike();
        } 
        else {
            return null;
        }
    }
}


