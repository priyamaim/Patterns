import java.util.Scanner;
public class character_half_pyramid {
    static void main() {
        Scanner scanner= new Scanner(System.in);
        System.out.print("enter the starting charcter: ");
        char start = scanner.next().charAt(0);
        scanner.close();
        System.out.print("Enter the ending character: ");
        char end = scanner.next().charAt(0);
        for(char ch=start;ch<=end;ch++){
            for(char c=start;c<=ch;c++){
                System.out.print(c);
            }
            System.out.println();
        }
    }
}
