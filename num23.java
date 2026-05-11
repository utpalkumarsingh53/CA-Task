//23. Write a program to find the sum of the cubes of digits of a number.
import java.util.Scanner;
public class num23 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, digit, sum = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        while (num > 0) {
            digit = num % 10;
            sum = sum + (digit * digit * digit);
            num = num / 10;
        }

        System.out.println("Sum of cubes of digits = " + sum);
    }
}