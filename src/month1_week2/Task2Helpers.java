package month1_week2;

public class Task2Helpers {
    public static void main(String[] args) {
        System.out.println(isEven(-7));
        System.out.println(maxOfThree(3, 9, 5));
        System.out.println(maxOfThree(3, 5, 9));
        System.out.println(maxOfThree(7, 7, 7));
        printLine(8, '-');
    }

    private static boolean isEven(int n) {
        return n % 2 == 0;
    }

    private static int maxOfThree(int a, int b, int c) {
        int max = a;
        max = max < b ? b : max;
        max = max < c ? c : max;
        return max;
    }

    static void printLine(int length, char symbol) {
        for (int i = 0; i < length; i++) {
            System.out.print(symbol);
        }
        System.out.println();
    }
}
