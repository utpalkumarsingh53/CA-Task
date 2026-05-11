//22. Write a program to check whether a number is an Armstrong number.
import java.util.Scanner;
public class num22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, original, digit, sum = 0;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        original = num;

        while (num > 0) {
            digit = num % 10;
            sum = sum + (digit * digit * digit);
            num = num / 10;
        }

        if (original == sum) {
            System.out.println("Armstrong Number");
        } else {
            System.out.println("Not an Armstrong Number");
        }
    }
}