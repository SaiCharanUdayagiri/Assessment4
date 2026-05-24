package Vehicle;
import com.learn.Assessment4.*;


public class Car implements Vehicle {

	@Override
	public String brand() {
		// TODO Auto-generated method stub
		System.out.println("Range Rover");
		return "Car";
	}

	@Override
	public double dayPrice(int days) {
		// TODO Auto-generated method stub
		System.out.println("1000 per day");
		return days*1000;
	}

}
