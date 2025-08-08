// package Pattern_Questions;

import java.util.Scanner;

public class Number_Changing_Pyramid {



    public static void Number_Changing(int n) {
        int a = 1;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(a++ + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner foo = new Scanner(System.in);
        int k = foo.nextInt();
        Number_Changing(k);
        foo.close();
        
    }
}
