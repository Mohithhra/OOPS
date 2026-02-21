import java.util.*;

public class Project1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Choose Account Type");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        int choice = sc.nextInt();
        sc.nextLine();   // clear buffer

        System.out.println("Enter account details in format: Name | AccountNumber | Balance");
        String details = sc.nextLine();

        String[] data = details.split("\\|");

        if (data.length != 3) {
            System.out.println("Invalid input format.");
            sc.close();
            return;
        }

        String name = data[0].trim();
        String accNo = data[1].trim();
        double balance = Double.parseDouble(data[2].trim());

        BankAccount acc;

        if (choice == 1) {
            acc = new SavingsAccount(name, accNo, balance);
        } 
        else if (choice == 2) {
            acc = new CurrentAccount(name, accNo, balance);
        } 
        else {
            System.out.println("Invalid Account Type");
            sc.close();
            return;
        }

        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        int op = sc.nextInt();

        if (op == 1) {
            System.out.println("Enter deposit amount:");
            double amt = sc.nextDouble();
            acc.deposit(amt);
        } 
        else if (op == 2) {
            System.out.println("Enter withdrawal amount:");
            double amt = sc.nextDouble();
            acc.withdraw(amt);
        } 
        else {
            System.out.println("Invalid Operation");
        }

        System.out.println("\nAccount Details:");
        acc.display();

        sc.close();
    }
}


// Abstract Class
abstract class BankAccount {

    protected String name;
    protected String accountNumber;
    protected double balance;

    BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    abstract void deposit(double amount);
    abstract void withdraw(double amount);

    void display() {
        System.out.println("Account Holder Name: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: ₹" + balance);
    }
}


// Savings Account
class SavingsAccount extends BankAccount {

    SavingsAccount(String name, String accountNumber, double balance) {
        super(name, accountNumber, balance);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } 
        else if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } 
        else {
            System.out.println("Insufficient balance.");
        }
    }
}


// Current Account
class CurrentAccount extends BankAccount {

    CurrentAccount(String name, String accountNumber, double balance) {
        super(name, accountNumber, balance);
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } 
        else if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        } 
        else {
            System.out.println("Insufficient balance.");
        }
    }
}