import java.util.Scanner;
public class Smallest{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first number");
        int n1 = sc.nextInt();
        System.out.println("Enter second number");
        int n2 = sc.nextInt();
        if (n1 == n2){
            System.out.println(n1 + "and" +n2 +"is equal");
        }
        else if (n1>n2){
            System.out.println(n2+ "is smallest");
        }
        else{
            System.out.println(n1+ "is smallest");
        }
    }
}