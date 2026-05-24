package Payroll;

public class Employee {
	protected String name;
	protected double salary;
	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}
	public double calBonus() {
		return salary*0.05;
	}
	public void display() {
		System.out.println("employee Name:"+name);
		System.out.println("salary:"+salary);
	}
	

}
