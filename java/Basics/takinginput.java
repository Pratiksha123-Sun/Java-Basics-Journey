
import java.util.Scanner;

public class takinginput {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value of num1");
        int num1 = sc.nextInt();

        System.out.println("Enter value of num2");
        int num2 = sc.nextInt();

        System.out.println("Sum of num1 and num2 is " + (num1 + num2));

        sc.close();
    }
}
