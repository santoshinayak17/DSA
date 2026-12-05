package recursion;

import java.util.Scanner;

public class Fibonacci {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        System.out.println(fibo(n));
    }

    private static int fibo(int n) {

        if( n == 1 || n == 2){
            return 1;
        }else{
            return fibo(n-1)+fibo(n-2);
        }
    }
}
