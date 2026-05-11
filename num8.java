//8. Write a program to calculate the salary of a person (basic + allowances – deductions like this 5 attributes).
import java.util.Scanner;
public class num8{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double basicSalary, hra, da, allowance, deduction, netSalary;

        System.out.print("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();

        System.out.print("Enter HRA: ");
        hra = sc.nextDouble();

        System.out.print("Enter DA: ");
        da = sc.nextDouble();

        System.out.print("Enter Other Allowance: ");
        allowance = sc.nextDouble();

        System.out.print("Enter Deduction: ");
        deduction = sc.nextDouble();

        netSalary = basicSalary + hra + da + allowance - deduction;

        System.out.println("Net Salary = " + netSalary);
    }
}
