package month1_week2;

import java.util.Scanner;

public class Task1RefactorSumOfNumbers {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter ur num: ");
        int num = scan.nextInt();

        System.out.println(num + " → Сумма цифр: " + sumOfDigitsMath(num) + ", цифр: " + countDigitsMath(num));
    }

    private static int countDigits(int number) {
        number = Math.abs(number);
        return String.valueOf(number).length();
    }

    private static int countDigitsMath(int number) {
        number = Math.abs(number);
        int counter = 0;
        if (number == 0) {
            return 1;
        }
        while (number > 0) {
            number /= 10;
            counter++;
        }
        return counter;
    }

    private static int sumOfDigits(int number) {
        number = Math.abs(number);
        int sum = 0;
        String stringNum = String.valueOf(number);
        for (int i = 0; i < stringNum.length(); i++) {
            sum += stringNum.charAt(i) - '0';
        }
        return sum;
    }

    private static int sumOfDigitsMath(int number) {
        number = Math.abs(number);
        int digits = countDigitsMath(number), sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }
}
