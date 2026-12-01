package constractors;

import java.util.Scanner;

public class Bank_driver {
	public static void main(String[] args) {
		
		Bank_account acc1=new Bank_account("harii",3456);
		acc1.profile();
		Scanner s=new Scanner(System.in);
		System.out.println("Enetr the amount to deposit :");
		int d1=s.nextInt();
		
		acc1.deposit(d1);
		acc1.withdraw(345);
		
	}

}
