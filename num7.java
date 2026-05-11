//7. Write a program to swap two numbers without using a third variable.
import java.util.Scanner;
public class num7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After Swapping:");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);
    }
}
