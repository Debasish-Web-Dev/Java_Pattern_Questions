// package Pattern_Questions;

import java.util.Scanner;

public class Square_Hollow_Pattern {

    public static void Square_Hollow(int n) {
        
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i==0 || j==0 || i==n-1 || j==n-1){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        
        
    }
    public static void main(String[] args) {
        Scanner foo = new Scanner(System.in);
        int k = foo.nextInt();
        Square_Hollow(k);
        foo.close();
    }
}