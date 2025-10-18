package onlinejavaclass.test;

import java.util.Scanner;

public class PalindromeNumbers {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter number: ");
	        int n = sc.nextInt();
	        int temp = n, rev = 0;

	        while (n != 0) {
	            rev = rev * 10 + n % 10;
	            n /= 10;
	        }

	        if (rev == temp)
	            System.out.println("Palindrome number");
	        else
	            System.out.println("Not palindrome");
	    }
	}


