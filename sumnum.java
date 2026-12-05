import java.util.Scanner;
public class sumnum{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first num:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second num:");
        int num2 = sc.nextInt();
        int sum = num1 + num2;
        if (sum%2 == 0){
            System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum + " which is an Even Number");
        }
        else{
            System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum + " which is an Odd Number");
        }
    }
}