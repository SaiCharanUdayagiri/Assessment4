package Payroll;

public class Developer extends Employee {

	public Developer(String name, double salary) {
		super(name, salary);
		// TODO Auto-generated constructor stub
	}
	public double calBonus() {
		return salary*0.07;
	}

}
