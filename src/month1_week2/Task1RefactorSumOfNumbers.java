package month1_week2;

import java.util.Scanner;

public class Task1RefactorSumOfNumbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter ur num: ");
        int num = scan.nextInt();
        int positiveNum = Math.abs(num);

        System.out.println(num + " → Сумма цифр: " + sumOfDigits(positiveNum) + ", цифр: " + countDigits(positiveNum));
    }

    private static int countDigits(int number) {
        return String.valueOf(number).length();
    }

    private static int sumOfDigits(int number) {
        int sum = 0;
        String stringNum = String.valueOf(number);
        for (int i = 0; i < stringNum.length(); i++) {
            sum += stringNum.charAt(i) - '0';
        }
        return sum;
    }
}
