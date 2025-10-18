package onlinejavaclass.test;

import java.util.Scanner;

public class GradeSwitch {
	
	    public static void main(String[] args) {
	        @SuppressWarnings("resource")
			Scanner sc = new Scanner(System.in);
	        System.out.print("Enter marks: ");
	        int marks = sc.nextInt();
	        int grade = marks / 10;

	        switch(grade) {
	            case 10: case 9: System.out.println("Grade A"); break;
	            case 8: System.out.println("Grade B"); break;
	            case 7: System.out.println("Grade C"); break;
	            case 6: System.out.println("Grade D"); break;
	            default: System.out.println("Fail");
	        }
	    }
	}



