import java.util.Scanner;

public class combined_pyramid {
    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the no. of rows:");
        int n=scanner.nextInt();
        scanner.close();
        for(int i=1;i<n;i++) {
            for (int k = 1; k <= n - i; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n;i>=1;i--) {
            for (int k = 1; k <= n - i; k++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
