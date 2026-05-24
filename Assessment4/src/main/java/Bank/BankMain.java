package Bank;

import java.util.Scanner;

public class BankMain {
 
    public static void main(String[] args) {
 
        Scanner input = new Scanner(System.in);
 
        System.out.print("Enter Savings Account ID: ");
        int sId = input.nextInt();
 
        System.out.print("Enter Initial Balance for Savings: ");
        double sBalance = input.nextDouble();
 
        Account savings = new Savings(sId, sBalance);
 
        System.out.println("Savings Account Interest: "
                + savings.calculateInterest());
 
        System.out.print("Enter Current Account ID: ");
        int cId = input.nextInt();
 
        System.out.print("Enter Initial Balance for Current: ");
        double cBalance = input.nextDouble();
 
        Account current = new Current(cId, cBalance);
 
        System.out.println("Current Account Interest: "
                + current.calculateInterest());
 
        input.close();
    }
}
 