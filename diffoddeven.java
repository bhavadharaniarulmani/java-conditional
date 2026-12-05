import java.util.Scanner;
public class diffoddeven{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first num:");
        int num1 = sc.nextInt();
        System.out.println("Enter the second num:");
        int num2 = sc.nextInt();
        int diff = num1 - num2;
        if (diff%2 == 0){
            System.out.println("The difference between " + num1 + " and " + num2 + " is " + diff + " which is an Even Number");
        }
        else{
            System.out.println("The difference between " + num1 + " and " + num2 + " is " + diff + " which is an Odd Number");
        }
    }
}