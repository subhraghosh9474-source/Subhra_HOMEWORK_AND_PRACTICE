package com.bank;

public class BankAccount {
	
private String accountNumber;
private double balance;
private String customerName;
public BankAccount(String accountNumber,double balance,String customerName) {
	this.accountNumber=accountNumber;
	this.balance=balance;
	this.customerName=customerName;
}

public void deposit(double amount) {
	this.balance+=amount;
	System.out.println("total balance is= " +   this.balance);
	}


public void withdrawl(double amount) {
	if(validateAmount(amount)) {
	this.balance-=amount;
	System.out.println("remaining balance is= " +   this.balance);
	}
	else {
		System.out.println("you don't have enough money for withdrawal.");
	}

	}
public void getBalance() {
	 
	 System.out.println("your account balance is= " +   this.balance);

	}
public void getAccountInfo() {
	System.out.println("customername=  " +  this.customerName  +  "\naccountnumber=  " + this.accountNumber + "\nbalance =  "+  this.balance);
	}
private boolean validateAmount(double amount) {
	if (amount<=this.balance)
		return true;
	else 
		return false;
	
}

}


