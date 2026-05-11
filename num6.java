//6. Write a program to swap two numbers using a third variable.
import java.util.Scanner;
public class num6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a, b, temp;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        temp = a;
        a = b;
        b = temp;

        System.out.println("After Swapping:");
        System.out.println("First number = " + a);
        System.out.println("Second number = " + b);
    }
}