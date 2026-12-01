import java.util.Scanner;

public class SumOfTwoNumbers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, sum = 0;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        for (int i = 1; i <= 2; i++) {

            if (i == 1) {
                sum += a;
                continue;
            }

            if (i == 2) {
                sum += b;
                break;
            }
        }

        System.out.println("Sum = " + sum);

        sc.close();
    }
}