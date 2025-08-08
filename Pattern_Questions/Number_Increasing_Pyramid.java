// package Pattern_Questions;

// import java.util.Scanner;



// public class Number_Increasing_Pyramid {


//     public static void Number_Increasing(int n) {
//         for(int i=1;i<=n;i++){
//             for(int j=1;j<=i;j++){
//                 System.out.print(j + " ");
//             }
//             System.out.println();
//         }
//     }
//     public static void main(String[] args) {
//         Scanner foo = new Scanner(System.in);
//         int k = foo.nextInt();
//         Number_Increasing(k);
//         foo.close();
//     }
// }



// Number-Increasing Reverse Pyramid Pattern



// package Pattern_Questions;

import java.util.Scanner;



public class Number_Increasing_Pyramid {


    public static void Number_Increasing_reverse(int n) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner foo = new Scanner(System.in);
        int k = foo.nextInt();
        Number_Increasing_reverse(k);
        foo.close();
    }
}
