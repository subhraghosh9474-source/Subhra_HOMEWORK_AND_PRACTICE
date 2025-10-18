package onlinejavaclass.test;

import java.util.Scanner;

public class CountDigit {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number: ");
	        int n = sc.nextInt();
	        int count = 0;

	        while (n != 0) {
	            count++;
	            n /= 10;
	        }

	        System.out.println("Total digits = " + count);
	    }
	}



