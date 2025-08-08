import java.util.Scanner;

public class Reverse_Left_Half_Pyramid_Pattern {

    public static void Reverse_Left_Half_Pyramid(int n) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n-i+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Reverse_Left_Half_Pyramid(n);
        sc.close();
    }
}
