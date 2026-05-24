package Bank;

public class Current extends Account {

	public Current(int accountNumber,double balance) {
		super(accountNumber,balance);
	}
	public double calculateInterest() {
		return 0.0;
	}

}
