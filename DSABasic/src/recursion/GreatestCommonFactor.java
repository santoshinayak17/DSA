package recursion;

import java.util.Scanner;

public class GreatestCommonFactor {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number:");
        int a = sc.nextInt();
        System.out.println("Enter second number:");
        int b = sc.nextInt();
        int g=findgcd(a,b);
        System.out.println("The greatest common factor of the numbeers is:"+g);
    }

    private static int findgcd(int a, int b) {
        if(b==0){
            return a;
        }

        return findgcd(b,a%b);
    }
}
