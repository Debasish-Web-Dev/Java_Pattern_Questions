// package Pattern_Questions;

import java.util.Scanner;

public class Number_Triangle_Pattern {
    public static void Number_Triangle(int n) {
        for(int i=0;i<n;i++){
            for(int j=0;j<n-i;j++){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print(i+1 + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner foo = new Scanner(System.in);
        int k = foo.nextInt();
        Number_Triangle(k);
        foo.close();
    }
}
