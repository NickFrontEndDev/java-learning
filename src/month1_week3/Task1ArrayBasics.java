package month1_week3;

import java.util.Arrays;

public class Task1ArrayBasics {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 9, 2};

        System.out.println("Length: " + arr.length);
        System.out.println("First: " + arr[0]);
        System.out.println("Last: " + arr[arr.length - 1]);

        for (int i = 0; i < arr.length; i++) {
            System.out.println(i + ": " + arr[i]);
        }

        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();

        System.out.println(Arrays.toString(arr));
    }
}
