package Bank;

public abstract class Account {
	protected int accountNumber;
	protected double balance;
	public Account(int accountNumber, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
    public void deposit(double amount) {
    	balance +=amount;
    }
    public abstract double calculateInterest();
}
