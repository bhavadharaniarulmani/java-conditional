
import java.util.Scanner;

public class fisdig {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a 3-digit number:");
        int n = sc.nextInt();

        int first = n / 100;

        if (first % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}
