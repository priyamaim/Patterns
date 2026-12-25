import java.util.Scanner;
public class Number_bridge {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the no. of rows: ");
        int n=sc.nextInt();
        sc.close();
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j);
            }
            for(int j=1;j<=(2*n-2*i);j++){
                System.out.print(" ");
            }
            for(int j=i;j>=1;j--){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
