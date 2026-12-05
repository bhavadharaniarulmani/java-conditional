
import java.util.Scanner;

public class digicount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number:");
        int n = sc.nextInt();

        n = Math.abs(n);

        if (n >= 0 && n <= 9) {
            System.out.println("Single digit");
        } else if (n >= 10 && n <= 99) {
            System.out.println("Two digit");
        } else if (n >= 100 && n <= 999) {
            System.out.println("Three digit");
        } else {
            System.out.println("More than three digits");
        }
    }
}
