import java.util.Scanner;
public class alternating_numbers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int n=sc.nextInt();
        sc.close();
        for(int i=1;i<=n;i++){
            int temp=i%2;
            for(int j=1;j<=i;j++){
                System.out.print(temp);
                temp=1-temp;
            }
            System.out.println();
        }
    }
}
