package Payroll;

public class Manager extends Employee {

	public Manager(String name, double salary) {
		super(name, salary);
		// TODO Auto-generated constructor stub
	}
	public double calBonus() {
		return salary*0.10;
	}

}
