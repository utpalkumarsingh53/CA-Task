//21. Write a program to check whether a number is a Palindrome.
import java.util.Scanner;
public class num21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int num, reverse = 0, digit, original;

        System.out.print("Enter a number: ");
        num = sc.nextInt();

        original = num;

        while (num > 0) {
            digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        if (original == reverse) {
            System.out.println("Palindrome Number");
        } else {
            System.out.println("Not a Palindrome Number");
        }
    }
}