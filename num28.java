//28. Write a program to count the prime numbers in an array.
import java.util.Scanner;
public class num28{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n, countPrime = 0;

        System.out.print("Enter size of array: ");
        n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            int count = 0;

            for (int j = 1; j <= arr[i]; j++) {
                if (arr[i] % j == 0) {
                    count++;
                }
            }

            if (count == 2) {
                countPrime++;
            }
        }

        System.out.println("Total Prime Numbers = " + countPrime);
    }
}