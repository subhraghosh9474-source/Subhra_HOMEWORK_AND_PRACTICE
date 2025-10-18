package onlinejavaclass.test;

import java.util.Scanner;

public class ArithmeticSwitch {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter two numbers: ");
	        double a = sc.nextDouble(), b = sc.nextDouble();
	        System.out.print("Enter operator (+, -, *, /): ");
	        char op = sc.next().charAt(0);

	        switch(op) {
	            case '+': System.out.println("Sum = " + (a + b)); break;
	            case '-': System.out.println("Difference = " + (a - b)); break;
	            case '*': System.out.println("Product = " + (a * b)); break;
	            case '/': System.out.println("Quotient = " + (a / b)); break;
	            default: System.out.println("Invalid operator!");
	        }
	    }
	}



