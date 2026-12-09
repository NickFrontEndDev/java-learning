package month1_week2;

public class Task4Rectangle {
    public static void main(String[] args) {
        printRectangle(5, 3, '*');
        printRectangle(3, 2, '#');
    }

    private static void printRectangle(int width, int height, char symbol) {
        for (int i = 0; i < height; i++) {
            Task2Helpers.printLine(width, symbol);
        }
    }
}
