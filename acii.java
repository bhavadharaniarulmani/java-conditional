
import java.util.Scanner;

public class acii {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        int a = (int) ch;

        if (a % 2 == 0) {
            System.out.println("ASCII value is Even");
        } else {
            System.out.println("ASCII value is Odd");
        }
    }
}
