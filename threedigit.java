import java.util.Scanner;
public class threedigit{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        if ( 100 <= num && num <= 999 || -999 <= num && num <= -100){
            System.out.println(num + " is a Three Digit Number");
        }
        else{
            System.out.println(num + " is not a Three Digit Number");
        }
    }
}