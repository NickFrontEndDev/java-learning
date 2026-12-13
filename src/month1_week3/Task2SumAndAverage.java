package month1_week3;

public class Task2SumAndAverage {
    public static void main(String[] args) {
        int[] arr1 = {5, 3, 8, 1, 9, 2};
        int[] arr2 = {};
        System.out.println("Sum: " + sum(arr1));
        System.out.printf("Average: %.2f%n", average(arr1));
        System.out.println("Sum: " + sum(arr2));
        System.out.printf("Average: %.2f%n", average(arr2));
    }

    private static int sum(int[] numbers) {
        int sum = 0;
        for (int item : numbers) {
            sum += item;
        }
        return sum;
    }

    private static double average(int[] numbers) {
        if (numbers.length == 0) return 0;
        return (double) sum(numbers) / numbers.length;
    }
}
