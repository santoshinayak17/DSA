package recursion;

import java.util.Scanner;

public class Factorial {


    static void main() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        System.out.println(factorial(n));

    }

    private static int factorial(int n) {
        if(n == 0){
            return 1;
        }else{
            return n*factorial(n-1);
        }
    }

}
