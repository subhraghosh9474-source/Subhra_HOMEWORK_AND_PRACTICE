package com.bank;

public class Main {
public static void main(String[] args) {
	BankAccount cus1=new BankAccount("101010101010", 10000.00, "SUBHRA GHOSH");
	//cus1.getAccountInfo();
	cus1.withdrawl(9000.00);
	cus1.deposit(2000.00);
	cus1.withdrawl(5000.00);
}

}
