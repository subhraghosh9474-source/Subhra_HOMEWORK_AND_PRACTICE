package onlinejavaclass.test;
import java.util.Scanner;

public class Ascii_values {
	
	public static void main(String[] args) {
		Scanner input= new Scanner(System.in);
		System.out.println("ENTER A CHARACTER: ");
		char ch=input.next().charAt(0);

		int value= (int)ch;
		System.out.println("the ascii value of the character:" +  value );
	input.close();
	}

}
