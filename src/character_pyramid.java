import java.util.Scanner;

public class character_pyramid {
    static void main() {
        Scanner scanner= new Scanner(System.in);
        System.out.print("enter the starting charcter: ");
        char start = scanner.next().charAt(0);
        System.out.print("Enter the ending character: ");
        char end = scanner.next().charAt(0);
        scanner.close();
        for(char ch=start;ch<=end;ch++){
            for(int c=1;c<=end-ch;c++){
                System.out.print(" ");
            }
            for(char c=start;c<ch;c++){
                System.out.print(c);
            }
            for(char c=ch;c>=start;c--){
                System.out.print(c);
            }

            System.out.println();
        }
    }
}
