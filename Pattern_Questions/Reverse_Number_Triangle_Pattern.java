import java.util.Scanner;

public class Reverse_Number_Triangle_Pattern {

    public static void Reverse_Number_Triangle(int n) {
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i-1;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=n-i+1;j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Reverse_Number_Triangle(n);
        sc.close();
        
    }
}
