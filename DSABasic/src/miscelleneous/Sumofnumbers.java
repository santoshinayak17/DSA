package miscelleneous;

import java.util.Scanner;

public class Sumofnumbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        System.out.println("Sum of numbers:"+(n*(n+1)/2));

    }
}
