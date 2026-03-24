import java.util.*;

public class MiniApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Payment Method (UPI/Card/NetBanking): ");
        String method = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        OnlinePayment payment = new OnlinePayment(name, method, amount);

        payment.pay(amount);
        payment.generateReceipt();

        sc.close();
    }
}

interface Payment {
    void pay(double amount);
}

interface Receipt {
    void generateReceipt();
}

class OnlinePayment implements Payment, Receipt {
    private String customerName;
    private String paymentMethod;
    private double amount;

    public OnlinePayment(String customerName, String paymentMethod, double amount) {
        this.customerName = customerName;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
    }

    public void pay(double amount) {
        System.out.println("Processing payment of ₹" + amount + " through " + paymentMethod + "...");
        System.out.println("Payment Successful!");
    }

    public void generateReceipt() {
        System.out.println("----- Receipt -----");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Amount Paid: ₹" + amount);
        System.out.println("-------------------");
    }
}

