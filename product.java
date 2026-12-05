
import java.util.Scanner;

public class product {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter two numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();

        int p = a * b;

        if (p > 0) {
            System.out.println("Positive");
        } else if (p < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    }
}
