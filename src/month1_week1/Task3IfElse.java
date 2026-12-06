package month1_week1;

import java.util.Scanner;

public class Task3IfElse {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter ur num: ");
        int num = scan.nextInt();
        String positiveText;
        if (num > 0) {
            positiveText = "Положительное";
        } else if (num == 0) {
            positiveText = "Ноль";
        } else {
            positiveText = "Отрицательное";
        }
        String parityText = num % 2 == 0 ? "четное" : "нечетное";
        System.out.println(num + ": " + positiveText + ", " + parityText);
    }
}