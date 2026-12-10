package month1_week2;

import java.util.Scanner;

public class Task5StringAnalyzer {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter string: ");
        String ans = scan.nextLine().trim();
        System.out.println("Length: " + ans.length());
        System.out.println("Uppercase: " + ans.toUpperCase());
        System.out.println("First character: " + ans.charAt(0)  );
        System.out.println("Last character: " + ans.charAt(ans.length() - 1));
        System.out.println("Vowels: " + countVowels(ans));
    }

    private static int countVowels(String text) {
        int vowels = 0;
        text = text.toLowerCase();

        for (int i = 0; i < text.length(); i++) {
            String character = text.charAt(i) + "";
            boolean isVowels = character.indexOf('a') != -1 || character.indexOf('o') != -1 || character.indexOf('u') != -1 || character.indexOf('e') != -1 || character.indexOf('i') != -1;
            if (isVowels) vowels++;
        }

        return vowels;
    }
}
