package constractors;

public class Bank_account {
	long accno;
	String name;
	double balance;

	public Bank_account(String name,long acc_no) {
		this.name=name;
		accno=acc_no;
	}
	public Bank_account(String name,long acc_no,double bal) {
		this.name=name;
		accno=acc_no;
		balance=bal;
	}
	public void checkbalance() {
		System.out.println("holder balance= " +balance);
	}
	public void deposit(double amt) {
		if(amt>0) {
		balance+=amt;
		System.out.println("After deposit");
		}else {
			System.out.println("Invaild amt");
		}
		checkbalance();
	}
	public void withdraw(double amt) {
		if (amt<=balance) {
			balance-=amt;
			System.out.println("After with draw,");
		}else {
			System.out.println("Invalid amt");
		}
		checkbalance();
	}
	public void profile() {
		System.out.println("name of the account holder: " +name);
		System.out.println("holders account number:  "+ accno);
		System.out.println("Current balance :" +balance);
	}
}

