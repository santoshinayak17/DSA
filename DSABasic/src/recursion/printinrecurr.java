package recursion;

import java.util.Scanner;

public class printinrecurr {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        printInRecc(n);
    }

    private static void printInRecc(int n) {
        if(n==0){
            return;
        }
        printInRecc(n-1);
        System.out.println(n+" ");
    }
}
