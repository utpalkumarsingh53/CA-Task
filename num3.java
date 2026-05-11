//3. Write a program to calculate the Area of a Circle.
import java.util.Scanner;
public class num3{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double radius, area;

        System.out.print("Enter radius: ");
        radius = sc.nextDouble();

        area = 3.14 * radius * radius;

        System.out.println("Area of Circle = " + area);
    }
}