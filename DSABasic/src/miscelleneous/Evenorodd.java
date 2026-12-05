package miscelleneous;

import java.util.Scanner;

public class Evenorodd {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        System.out.println("The number is:"+evenOrOdd(n));
    }

    private static String evenOrOdd(int n) {
        if((n & 1) ==0){
            return "Even";
        }else{
            return "odd";
        }
    }
}
