import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int n = sc.nextInt();
        long fact = 1;

        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                fact = fact * i;
            }
            System.out.println("Factorial = " + fact);
        } else if (n == 0) {
            System.out.println("Factorial = 1");
        } else {
            System.out.println("Factorial is not defined for negative numbers.");
        }

        sc.close();
    }
}