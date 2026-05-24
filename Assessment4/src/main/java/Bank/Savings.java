package Bank;

public class Savings extends Account {

	public Savings(int accountNumber, double balance) {
		super(accountNumber, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateInterest() {
		// TODO Auto-generated method stub
		return balance * 0.04;
	}

}
