import java.util.Scanner;
public class concentric_number_square {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number : ");
        int n=sc.nextInt();
        sc.close();
        int k = n;
        for(int i=1;i<n;i++){
            for(int j=n;j>=k;j--){
                if(j==1)break;
                System.out.print(j);
            }
            for(int j=2;j<=(2*n-2*i);j++) {
                System.out.print(k);
            }
            for(int j=k;j<=n;j++){
                System.out.print(j);
            }
            k--;
            System.out.println();
        }
        k--;
        for(int i=n;i>=1;i--){
            k++;
            for(int j=n;j>=k;j--){
                if(j==1)break;
                System.out.print(j);
            }
            for(int j=2;j<=2*n-2*i;j++){
                System.out.print(k);
            }
            for(int j=k;j<=n;j++){
                System.out.print(j);
            }
            System.out.println();
        }
        }
    }
