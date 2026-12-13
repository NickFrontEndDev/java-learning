package month1_week3;

import java.util.Arrays;

public class Task3MinAndMax {
    public static void main(String[] args) {
        int[] arr1 = {5, 3, 8, 1, 9, 2};
        int[] arr2 = {-5, -2, -9} ;
        int[] arr3 = {7} ;
        log(arr1);
        log(arr2);
        log(arr3);
    }

    private static void log(int[] arr) {
        System.out.println(Arrays.toString(arr) + " -> max: " + max(arr) + ", min: " + min(arr));
    }

    private static int max(int[] numbers) {
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    private static int min(int[] numbers) {
        int min = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] < min) {
                min = numbers[i];
            }
        }
        return min;
    }
}
