import java.util.*;

public class HospitalProject {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Hospital Management System");
        System.out.println("1. Add Doctor");
        System.out.println("2. Add Patient");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {

            System.out.print("Enter Doctor Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Specialization: ");
            String specialization = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();

            Doctor d = new Doctor(name, age, specialization, salary);
            System.out.println("\nDoctor Details:");
            d.displayDoctor();
        }

        else if (choice == 2) {

            System.out.print("Enter Patient Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Disease: ");
            String disease = sc.nextLine();

            System.out.print("Enter Room Number: ");
            int room = sc.nextInt();

            Patient p = new Patient(name, age, disease, room);
            System.out.println("\nPatient Details:");
            p.displayPatient();
        }

        else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}

class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void displayPerson() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = specialization;
        this.salary = salary;
    }

    public void displayDoctor() {
        displayPerson();
        System.out.println("Specialization: " + specialization);
        System.out.println("Salary: " + salary);
    }
}

class Patient extends Person {
    private String disease;
    private int roomNumber;

    public Patient(String name, int age, String disease, int roomNumber) {
        super(name, age);
        this.disease = disease;
        this.roomNumber = roomNumber;
    }

    public void displayPatient() {
        displayPerson();
        System.out.println("Disease: " + disease);
        System.out.println("Room Number: " + roomNumber);
    }
}