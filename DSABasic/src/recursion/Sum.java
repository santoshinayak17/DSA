package recursion;

import java.util.Scanner;

public class Sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number:");
        int n = sc.nextInt();
        System.out.println(sum(n));
    }

    private static int sum(int n) {
        if(n==1){
            return 1;
        }else{
            return n + sum(n-1);
        }
    }
}
