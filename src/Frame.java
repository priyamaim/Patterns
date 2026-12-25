import java.util.Scanner;
public class Frame {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the no. of rows :");
        int n=sc.nextInt();
        sc.close();

        if (n <= 0) return;
        if (n == 1) {
            System.out.print("*");
            return;
        }
       for(int j=1;j<=n;j++){
           System.out.print("*");
       }
        System.out.println();
       for(int i=2;i<n;i++){
           System.out.print("*");
           for(int j=2;j<n;j++){
               System.out.print(" ");
           }
           System.out.println("*");
       }
       for(int j=1;j<=n;j++){
           System.out.print("*");
       }
    }
}
