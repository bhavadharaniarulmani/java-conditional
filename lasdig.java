
import java.util.Scanner;

public class lasdig {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a 3-digit number:");
        int n = sc.nextInt();

        int last = n / 10;

        if (last % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
    }
}
