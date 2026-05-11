//12. Write a program to print the series 2, 4, 6, … n.
import java.util.Scanner;

public class num12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;

        System.out.print("Enter value of n: ");
        n = sc.nextInt();

        for (int i = 2; i <= n; i += 2) {
            System.out.print(i + " ");
        }
    }
}