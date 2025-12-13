
abstract class BankAccountSummary {
	protected String accountHolder;
	protected double balance;

	public BankAccountSummary(String accountHolder, double balance) {
		this.accountHolder = accountHolder;
		this.balance = balance;
	}

	abstract void deposit(double balance);

	abstract void withdraw(double balance);

	public void balance() {
		System.out.println("balance " + balance);
	}

} // Abstraction hiding internal details

class SavingsAccounts extends BankAccountSummary {

	public SavingsAccounts(String accountHolder, double balance) {
		super(accountHolder, balance);
		// TODO Auto-generated constructor stub
	}

	@Override
	void deposit(double amount) {
		// TODO Auto-generated method stub
		balance += amount;
		System.out.println("deposited successfully");

	}

	@Override
	void withdraw(double amount) {
		// TODO Auto-generated method stub
		if (amount <= balance) {
			balance -= amount;
			System.out.println("withdraw successfully");
		} else {
			System.out.println("Insufficient Balance");
		}

	}

} // inheritance

class CurrentAccounts extends BankAccountSummary {

	public CurrentAccounts(String accountHolder, double balance) {
		super(accountHolder, balance);
	}

	@Override
	void deposit(double amount) {
		// TODO Auto-generated method stub
		balance += amount;
		System.out.println("deposited successfully");

	}

	@Override
	void withdraw(double amount) {

		balance -= amount;
		System.out.println("withdraw successfully");

	}

}

class BankApp{
	public static void main(String args[]) {
		SavingsAccounts acc1 =new SavingsAccounts("User1",1000);
		CurrentAccounts acc2 =new CurrentAccounts("User2",2000);
		
		acc1.deposit(1000);
		acc1.withdraw(500);
		acc1.balance();
		
		acc2.deposit(1000);
		acc2.withdraw(500);
		acc2.balance();
		
		
	}
}
