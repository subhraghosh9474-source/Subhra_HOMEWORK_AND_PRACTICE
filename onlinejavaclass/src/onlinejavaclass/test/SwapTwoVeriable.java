package onlinejavaclass.test;

public class SwapTwoVeriable {
    public static void main(String[] args) {
        int a = 10, b = 5;

        System.out.println("Before Swap: a = " + a + ", b = " + b);

        // 🔹 Method 1: Using Arithmetic
        a = a + b;  // a = 15
        b = a - b;  // b = 10
        a = a - b;  // a = 5

        System.out.println("After Swap (Arithmetic): a = " + a + ", b = " + b);
//
//        // Reset values
//        a = 10; 
//        b = 5;

//        // 🔹 Method 2: Using XOR
//        a = a ^ b;  // a = 15 (1010 ^ 0101 = 1111)
//        b = a ^ b;  // b = 10
//        a = a ^ b;  // a = 5

//        System.out.println("After Swap (XOR): a = " + a + ", b = " + b);
    }
}