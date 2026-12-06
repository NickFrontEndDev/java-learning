package month1_week1;

import java.util.Scanner;

public class Task2Math {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a, b;
        double result;

        System.out.println("Enter first num: ");
        a = scan.nextInt();
        System.out.println("Enter second num: ");
        b = scan.nextInt();

        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        if (b==0) {
            System.out.println("На ноль делить нельзя!");
        } else {
            System.out.println(a + " / " + b + " = " + (a / b));
        }
        if (b==0) {
            System.out.println("На ноль делить нельзя!");
        } else {
            System.out.println(a + " % " + b + " = " + (a % b));
        }
        result = (double) a / b;
        System.out.println(a + " / " + b + " (дробное) = " + result);
    }
}
