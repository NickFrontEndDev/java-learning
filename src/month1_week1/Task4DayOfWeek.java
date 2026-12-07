package month1_week1;

import java.util.Scanner;

public class Task4DayOfWeek {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter num between 1-7");
        int num = scan.nextInt();
        String werktagText;

        String dayOfWeek = switch (num) {
            case 1 -> "Montag ";
            case 2 -> "Dienstag ";
            case 3 -> "Mittwoch ";
            case 4 -> "Donnerstag ";
            case 5 -> "Freitag ";
            case 6 -> "Samstag ";
            case 7 -> "Sonntag ";
            default -> "";
        };

        if (num >= 1 && num <= 5) {
            werktagText = "(Werktag)";
        } else if (num >= 6 && num <= 7) {
            werktagText = "(Wochenende)";
        } else {
            werktagText = "Ungültiger Tag";
        }

        System.out.println(num + " -> " + dayOfWeek + werktagText);
    }
}
