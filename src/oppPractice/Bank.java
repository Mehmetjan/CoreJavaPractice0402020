package oppPractice;

import java.util.Scanner;

public class Bank {
	
	public   int accountNo = 435522;
	public int getBalance() {
		return balance;
	}

	public void setBalance(int balance) {
		this.balance = balance;
	}

	public int getAccountNo() {
		return accountNo;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	private  int pin = 1234;
	int balance = 2000; 
	
public  void accountInfo() {
	Scanner sc = new Scanner(System.in);
	System.out.println("please enter account number:");
	int accNo = sc.nextInt();
	System.out.println("pleae enter pin:");
   	int inputPin = sc.nextInt();
	
	if(inputPin == pin && accNo==accountNo) {
		
		System.out.println("please enter withdrow amount");
		
		} else {
			System.out.println("intvalid credentials!");
			
		}			
			int amount = sc.nextInt();	
	if(amount >2000) {
			System.out.println("insufficient amount");
			
		}else {
			System.out.println("please take your money!");
		}
	

	
}
	
	}

	

	

