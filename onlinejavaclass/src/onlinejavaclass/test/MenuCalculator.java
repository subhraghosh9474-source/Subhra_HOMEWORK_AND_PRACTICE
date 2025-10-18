package onlinejavaclass.test;

import java.util.Scanner;

public class MenuCalculator {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.println("1.Add 2.Subtract 3.Multiply 4.Divide");
	        System.out.print("Enter your choice: ");
	        int ch = sc.nextInt();
	        System.out.print("Enter two numbers: ");
	        double a = sc.nextDouble(), b = sc.nextDouble();

	        switch(ch) {
	            case 1: System.out.println("Sum = " + (a + b)); break;
	            case 2: System.out.println("Difference = " + (a - b)); break;
	            case 3: System.out.println("Product = " + (a * b)); break;
	            case 4: System.out.println("Quotient = " + (a / b)); break;
	            default: System.out.println("Invalid choice!");
	        }
	    }
	}



