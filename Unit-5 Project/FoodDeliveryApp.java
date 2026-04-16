
import java.util.Scanner;

public class FoodDeliveryApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("----- MENU -----");
        System.out.println("1. Pizza - 200");
        System.out.println("2. Burger - 150");
        System.out.println("3. Pasta - 180");
        System.out.print("Select item (1-3): ");

        int choice = sc.nextInt();

        int amount = 0;

        switch (choice) {
            case 1:
                System.out.println("Pizza selected");
                amount = 200;
                break;
            case 2:
                System.out.println("Burger selected");
                amount = 150;
                break;
            case 3:
                System.out.println("Pasta selected");
                amount = 180;
                break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        System.out.println("\nChoose payment method (card/upi/cash): ");
        sc.nextLine();
        String payType = sc.nextLine();

        PaymentStrategy strategy;

        if (payType.equalsIgnoreCase("card")) {
            strategy = new CardPayment();
        } 
        else if (payType.equalsIgnoreCase("upi")) {
            strategy = new UpiPayment();
        } 
        else if (payType.equalsIgnoreCase("cash")) {
            strategy = new CashPayment();
        } 
        else {
            System.out.println("Invalid payment method");
            return;
        }

        // ===== ORDER =====
        Order order = new Order(strategy);
        order.placeOrder(amount);

        sc.close();
    }
}

interface PaymentStrategy {
    void pay(int amount);
}

// ===== STRATEGIES =====
class CardPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Card");
    }
}

class UpiPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using UPI");
    }
}

class CashPayment implements PaymentStrategy {
    public void pay(int amount) {
        System.out.println("Paid " + amount + " using Cash");
    }
}

class Order {

    private PaymentStrategy strategy;

    public Order(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void placeOrder(int amount) {
        System.out.println("\nOrder placed successfully!");
        strategy.pay(amount);
    }
}

