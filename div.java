
import java.util.Scanner;

public class div {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        if (n % 2 == 0 && n % 5 == 0 && n % 8 != 0) {
            System.out.println("Valid number");
        } else {
            System.out.println("Not a valid number");
        }
    }
}
