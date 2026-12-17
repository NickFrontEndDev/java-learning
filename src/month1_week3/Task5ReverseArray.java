package month1_week3;

import java.util.Arrays;

public class Task5ReverseArray {
    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {4, 3, 2, 1};
        int[] arr3 = {};
        int[] arr4 = {7};
        System.out.print(Arrays.toString(arr1) + " -> ");
        reverseInPlace(arr1);
        System.out.println(Arrays.toString(arr1));
        System.out.print(Arrays.toString(arr2) + " -> ");
        reverseInPlace(arr2);
        System.out.println(Arrays.toString(arr2));
        System.out.print(Arrays.toString(arr3) + " -> ");
        reverseInPlace(arr3);
        System.out.println(Arrays.toString(arr3));
        System.out.print(Arrays.toString(arr4) + " -> ");
        reverseInPlace(arr4);
        System.out.println(Arrays.toString(arr4));
    }

    private static void reverseInPlace(int[] numbers) {
        int j = numbers.length - 1;
        int mid = numbers.length / 2;
        int temp;
        for (int i = 0; i < mid; i++) {
            temp = numbers[i];
            numbers[i] = numbers[j];
            numbers[j] = temp;
            j--;
        }
    }
}
