package month1_week3;

import java.util.Arrays;

public class Task7ArrayOfNames {
    public static void main(String[] args) {
        String[] names = {"Anna", "Ben", "Clara", "David", "Eva"};

        System.out.println("Longest: " + longestName(names));
        System.out.println("Longer than " + 3 + ": " + countLongerThan(names, 3));
    }

    private static String longestName(String[] names) {
        String longest = "";
        for (String name : names) {
            if (name.length() > longest.length()) {
                longest = name;
            }
        }
        return longest;
    }

    private static int countLongerThan(String[] names, int length) {
        int count = 0;
        for (String name : names) {
            if (name.length() > length) {
                count++;
            }
        }
        return count;
    }
}
