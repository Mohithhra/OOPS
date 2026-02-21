import java.util.*;
class Employee {
 private int employeeId;
 private String employeeName;
 private double salary;
 public Employee(int employeeId, String employeeName, double salary) {
 this.employeeId = employeeId;
 this.employeeName = employeeName;
 this.salary = salary;
 }
 public int getEmployeeId() {
 return employeeId;
 }
 public void setEmployeeId(int employeeId) {
 this.employeeId = employeeId;
 }
 public String getEmployeeName() {
 return employeeName;
 }
 public void setEmployeeName(String employeeName) {
 this.employeeName = employeeName;
 }
 public double getSalary() {
 return salary;
 }
 public void setSalary(double salary) {
 this.salary = salary;
 }
 public String toString() {
 return String.format("%-15s %-20s %-15.2f", employeeId, employeeName, salary);
 }
}
class EmployeeBO {
 public void displayEmployeeDetails(Employee[] empList) {
 System.out.println("Employee Details");
 for (Employee emp : empList) {
 System.out.println(emp);
 }
 }
}
public class Project2 {
 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 System.out.println("Enter the number of employees");
 int n = sc.nextInt();
 sc.nextLine();
 Employee[] empList = new Employee[n];
 for (int i = 0; i < n; i++) {
 System.out.println("Enter employee details");
 System.out.println("Enter Employee Id");
 int id = sc.nextInt();
 sc.nextLine();
 System.out.println("Enter Employee Name");
 String name = sc.nextLine();
 System.out.println("Enter Salary");
 double salary = sc.nextDouble();
 sc.nextLine();
 empList[i] = new Employee(id, name, salary);
 }
 EmployeeBO bo = new EmployeeBO();
 bo.displayEmployeeDetails(empList);
 sc.close();
 }
}