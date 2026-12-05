
import java.util.Scanner;

public class divsev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        if (n % 3 == 0 || n % 7 == 0) {
            System.out.println("Divisible by either 3 or 7");
        } else {
            System.out.println("Not divisible by 3 or 7");
        }
    }
}
