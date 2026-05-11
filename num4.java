//4. Write a program to calculate the Area of a Triangle.
import java.util.Scanner;

public class num4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double base, height, area;

        System.out.print("Enter base: ");
        base = sc.nextDouble();

        System.out.print("Enter height: ");
        height = sc.nextDouble();

        area = 0.5 * base * height;

        System.out.println("Area of Triangle = " + area);
    }
}