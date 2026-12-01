import java.util.Scanner;

public class SquareSum {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, i = 1, sum = 0;

        System.out.print("Enter the value of n: ");
        n = sc.nextInt();

        do {
            sum = sum + (i * i);
            i++;
        } while (i <= n);

        System.out.println("Sum of series = " + sum);

        sc.close();
    }
}