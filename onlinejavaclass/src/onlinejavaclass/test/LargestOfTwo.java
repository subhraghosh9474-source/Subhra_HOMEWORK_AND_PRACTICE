package onlinejavaclass.test;

import java.util.Scanner;

class LargestOfTwo {
    public static void main(String[] args) {
        @SuppressWarnings("resource")
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter two numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a > b)
            System.out.println(a + " is larger");
        else if (b > a)
            System.out.println(b + " is larger");
        else
            System.out.println("Both are equal");
    }
}