package month1_week3;

import java.util.Arrays;

public class BonusTask {
    public static void main(String[] args) {
        int[] numbers1 = {5, 3, 8, 1, 9, 2};
        int[] numbers2 = {9, 9, 8};
        int[] numbers3 = {4, 4};
        int[] numbers4 = {1, 3};
        log(numbers1);
        log(numbers2);
        log(numbers3);
        log(numbers4);

        System.out.println(Arrays.toString(numbers1));
        System.out.println(Arrays.toString(numbers2));
        System.out.println(Arrays.toString(numbers3));
        System.out.println(Arrays.toString(numbers4));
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
        int first = numbers[0];
        int second = Integer.MIN_VALUE;
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > first) {
                second = first;
                first = numbers[i];
            } else if (numbers[i] > second && numbers[i] != first) {
                second = numbers[i];
            }
        }
        return second;
    }

    private static void sortArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] > numbers[j]) {
                    int temp = numbers[i];
                    numbers[i] = numbers[j];
                    numbers[j] = temp;
                }
            }
        }
    }
}
