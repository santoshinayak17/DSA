package miscelleneous;

import java.util.Scanner;

public class solidrectangle {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter row number:");
        int n = sc.nextInt();
        System.out.println("Enter column number");
        int m = sc.nextInt();
        solidRect(n,m);

    }

    private static void solidRect(int n, int m) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
