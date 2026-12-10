package month1_week2;

public class Task6ReverseAndPalindrome {
    public static void main(String[] args) {
        System.out.println(reverse("Hello"));
        System.out.println(isPalindrome("Anna"));
        System.out.println(isPalindrome("Racecar"));
        System.out.println(isPalindrome("Java"));
    }

    static String reverse(String text) {
        StringBuilder str = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            str.append(text.charAt(i));
        }
        return str.toString();
    }

    private static String reverse2(String text) {
        String result = "";
        for (int i = text.length() - 1; i >= 0; i--) {
            result += text.charAt(i);
        }
        return result;
    }

    private static boolean isPalindrome(String text) {
        return text.equalsIgnoreCase(reverse(text));
    }
}
