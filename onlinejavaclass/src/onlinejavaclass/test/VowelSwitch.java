package onlinejavaclass.test;

import java.util.Scanner;

public class VowelSwitch {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter a character: ");
	        char ch = sc.next().toLowerCase().charAt(0);

	        switch(ch) {
	            case 'a': case 'e': case 'i': case 'o': case 'u':
	                System.out.println("Vowel"); break;
	            default:
	                System.out.println("Consonant");
	        }
	    }
	}


	