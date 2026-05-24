package Payroll;
import java.util.Scanner;
 
public class Payroll {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        Employee emp;
 
        System.out.println("Enter Employee Details:");
 
        System.out.print("Name: ");
        String empName = sc.nextLine();
 
        System.out.print("Salary: ");
        double empSalary = sc.nextDouble();
        sc.nextLine();
 
        emp = new Employee(empName, empSalary);
 
        emp.display();
 
        System.out.println("Bonus: " + emp.calBonus());
 
        System.out.println();
 
        System.out.println("Enter Manager:");
 
        System.out.print("Name: ");
        String managerName = sc.nextLine();
 
        System.out.print("Salary: ");
        double managerSalary = sc.nextDouble();
        sc.nextLine();
 
        emp = new Manager(managerName, managerSalary);
 
        emp.display();
 
        System.out.println("Bonus: " + emp.calBonus());
 
        System.out.println();
 
        System.out.println("Enter Developer:");
 
        System.out.print("Name: ");
        String devName = sc.nextLine();
 
        System.out.print("Salary: ");
        double devSalary = sc.nextDouble();
 
        emp = new Developer(devName, devSalary);
 
        emp.display();
 
        System.out.println("Bonus: " + emp.calBonus());
 
        sc.close();
    }
}
 