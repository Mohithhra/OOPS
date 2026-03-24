import java.util.*;

public class Project3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Menu");
        System.out.println("1. Full Time Employee");
        System.out.println("2. Part Time Employee");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        EmployeeStatistics emp;

        if (choice == 1) {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String department = sc.nextLine();

            System.out.print("Enter years of experience: ");
            int experience = sc.nextInt();

            System.out.print("Enter salary: ");
            double salary = sc.nextDouble();

            System.out.print("Enter bonus: ");
            double bonus = sc.nextDouble();

            System.out.println("Employee Details:");
            emp = new FullTimeEmployee(name, department, experience, salary, bonus);
            emp.display();
        }
        else if (choice == 2) {
            System.out.print("Enter employee name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String department = sc.nextLine();

            System.out.print("Enter years of experience: ");
            int experience = sc.nextInt();

            System.out.print("Enter hours worked: ");
            int hours = sc.nextInt();

            System.out.print("Enter hourly rate: ");
            double rate = sc.nextDouble();

            System.out.println("Employee Details:");
            emp = new PartTimeEmployee(name, department, experience, hours, rate);
            emp.display();
        }
        else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
interface EmployeeStatistics {
    public void display();
}

abstract class Employee implements EmployeeStatistics {
    String name;
    String department;
    int experience;

    Employee(String name, String department, int experience) {
        this.name = name;
        this.department = department;
        this.experience = experience;
    }
}

class FullTimeEmployee extends Employee {
    private double salary;
    private double bonus;

    FullTimeEmployee(String name, String department, int experience,
                     double salary, double bonus) {
        super(name, department, experience);
        this.salary = salary;
        this.bonus = bonus;
    }

    public void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Years of Experience: " + experience);
        System.out.println("Salary: " + salary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + (salary + bonus));
    }
}

class PartTimeEmployee extends Employee {
    private int hoursWorked;
    private double hourlyRate;

    PartTimeEmployee(String name, String department, int experience,
                     int hoursWorked, double hourlyRate) {
        super(name, department, experience);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    public void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Years of Experience: " + experience);
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Salary: " + (hoursWorked * hourlyRate));
    }
}
