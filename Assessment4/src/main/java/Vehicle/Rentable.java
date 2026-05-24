
package Vehicle;
import java.util.Scanner;

 
public class Rentable {
 
    public static void main(String[] args) {
 
        Scanner sc = new Scanner(System.in);
 
        System.out.println("Enter vehicle:");
        String type = sc.next();
 
        System.out.println("No of days:");
        int days = sc.nextInt();
 
        Vehicle v;
 
        if (type.equalsIgnoreCase("car")) {
            v = new Car();
        } else {
            v = new Bike();
        }
 
        System.out.println("Vehicle name: " + v.brand());
        System.out.println("Total price is: " + v.dayPrice(days));
 
        sc.close();
    }
}