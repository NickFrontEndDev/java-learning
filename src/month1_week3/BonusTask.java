package month1_week3;

import java.util.Arrays;

public class BonusTask {
    public static void main(String[] args) {
        int[] numbers1 = {5, 3, 8, 1, 9, 2};
        int[] numbers2 = {9, 9, 8};
        int[] numbers3 = {4, 4};
        int[] numbers4 = {1, 3};
        int[] numbers5 = {1, 3, 3};
        log(numbers1);
        log(numbers2);
        log(numbers3);
        log(numbers4);
        log(numbers5);
    }

    private static void log(int[] numbers) {
        System.out.println(Arrays.toString(numbers) + " -> " + secondLargest2(numbers));
    }

    private static int secondLargest(int[] numbers) {
        int firstLargest = numbers[0];
        int secondLargest  = Integer.MIN_VALUE;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = numbers[i];
            } else if (numbers[i] > secondLargest && numbers[i] != firstLargest) {
                secondLargest = numbers[i];
            }
        }

        return secondLargest;
    }

    private static int secondLargest2(int[] numbers) {
        int[] arr = Arrays.copyOf(numbers, numbers.length);

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    arr[i] = Integer.MIN_VALUE;
                    break;
                }
            }
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] > arr[j]) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        return arr[arr.length - 2];
    }
}
