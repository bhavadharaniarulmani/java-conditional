
import java.util.Scanner;

public class samelast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (a % 10 == b % 10) {
            System.out.println("Same last digit");
        } else {
            System.out.println("Different last digit");
        }
    }
}
