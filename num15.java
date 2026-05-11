//15. Write a program to print the series 1 – 2 + 3 – 4 + 5 – 6 … n.
import java.util.Scanner;
public class num15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter value of n: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.print("-" + i + " ");
            } else {
                System.out.print(i + " ");
            }
        }
    }
}