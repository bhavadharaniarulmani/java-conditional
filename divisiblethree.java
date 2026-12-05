import java.util.Scanner;
public class divisiblethree{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number:");
        int num = sc.nextInt();
        if ( (num % 10) % 3 == 0){
            System.out.println(num + " is divisible by 3");
        }
        else{
            System.out.println(num + " is not divisible by 3");
        }
    }
}