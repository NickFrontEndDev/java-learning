package month1_week3;

public class Task4SearchAndCount {
    public static void main(String[] args) {
        int[] arr = {5, 3, 8, 1, 9, 2, 8};

        System.out.println("indexOf 8: " + indexOf(arr, 8));
        System.out.println("indexOf 7: " + indexOf(arr, 7));
        System.out.println("contains 9: " + contains(arr, 9));
        System.out.println("contains 4: " + contains(arr, 4));
        System.out.println("greater than 4: " + countGreaterThan(arr, 4));
    }

    private static int indexOf(int[] numbers, int target) {
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == target) {
                return i;
            }
        }
        return -1;
    }

    private static boolean contains(int[] numbers, int target) {
        return indexOf(numbers, target) != -1;
    }

    private static int countGreaterThan(int[] numbers, int limit) {
        int result = 0;
        for (int num : numbers) {
            if (num > limit) {
                result++;
            }
        }
        return result;
    }
}
