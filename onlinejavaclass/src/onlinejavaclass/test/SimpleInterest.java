package onlinejavaclass.test;

public class SimpleInterest {
public static void main(String[] args) {
	System.out.println("<-------SIMPLE INTEREST CALCULATION------->");
	int principle_price = 60000;
	double rate = 7.8;
	int time = 3;
	double simple_interest= ( principle_price* rate*time)/100;
	System.out.println("SIMPLE INTEREST=" +  simple_interest);
}
}
