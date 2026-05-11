//16. Write a program to find the sum of the series 1/2 + 2/3 + 3/4 + … n.
import java.util.Scanner;
public class num16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        double sum = 0;

        System.out.print("Enter value of n: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            sum = sum + (double)i / (i + 1);
        }

        System.out.println("Sum = " + sum);
    }
}