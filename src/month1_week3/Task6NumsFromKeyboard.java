package month1_week3;

import java.util.Arrays;
import java.util.Scanner;

public class Task6NumsFromKeyboard {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Wie viele Zahlen möchten Sie eingeben?");
        int length = scan.nextInt();
        int[] arr = new int[length];

        for (int i = 0; i < arr.length; i++) {
            System.out.println("Number " + (i + 1) + ": ");
            arr[i] = scan.nextInt();
        }

        System.out.println("Numbers: " + Arrays.toString(arr));

        System.out.println("Sum: " + Task2SumAndAverage.sum(arr));
        System.out.println("Max: " + Task3MinAndMax.max(arr));
        System.out.println("Even: " + countEven(arr));
        sort(arr);
        System.out.println("Sort: " + Arrays.toString(arr));
    }

    private static int countEven(int[] numbers) {
        int result = 0;
        for (int num : numbers) {
            if (num % 2 == 0) {
                result++;
            }
        }
        return result;
    }

    private static void sort(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = 0; j < numbers.length - 1; j++) {
                if (numbers[j] > numbers[j + 1]) {
                    int temp = numbers[j];
                    numbers[j] = numbers[j + 1];
                    numbers[j + 1] = temp;
                }
            }
        }
    }

    private static void sort2(int[] numbers) {
        for (int i = 0; i < numbers.length - 1; i++) {
            int minIndex = i, temp;
            int minNum = numbers[i];

            for (int j = i + 1; j < numbers.length; j++) {
                if (minNum > numbers[j]) {
                    minIndex = j;
                    minNum = numbers[j];
                }
            }
            temp = numbers[i];
            numbers[i] = numbers[minIndex];
            numbers[minIndex] = temp;
        }
    }
}
