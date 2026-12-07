package month1_week1;

public class Task7Table {
    public static void main(String[] args) {
        int tableSize = 9;
        for (int i = 1; i <= tableSize; i++) {
            for (int j = 1; j <= tableSize; j++) {
                System.out.printf("%4d", i * j);
            }
            System.out.println();
        }
    }
}
