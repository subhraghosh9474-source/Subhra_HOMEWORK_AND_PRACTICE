package onlinejavaclass.test;

import java.util.Scanner;

public class LargesDigit {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number: ");
	        int n = sc.nextInt();
	        int max = 0;

	        while (n != 0) {
	            int digit = n % 10;
	            if (digit > max)
	                max = digit;
	            n /= 10;
	        }

	        System.out.println("Largest digit = " + max);
	    }
	}



