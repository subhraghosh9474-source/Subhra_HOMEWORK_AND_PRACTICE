package onlinejavaclass.test;

import java.util.Scanner;

public class DigitOrChar {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter any character: ");
	        char ch = sc.next().charAt(0);

	        switch(Character.isDigit(ch) ? 1 : Character.isLetter(ch) ? 2 : 3) {
	            case 1: System.out.println("Digit"); break;
	            case 2: System.out.println("Alphabet"); break;
	            default: System.out.println("Special Character");
	        }
	    }
	}



