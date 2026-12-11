package month1_week3;

public class W3 {
    public static void main(String[] args) {
        System.out.println("reverse(\"Hello\"): " + reverse("Hello"));
        System.out.println("Anna: " + isPalindrome("Anna"));
        System.out.println("Racecar: " + isPalindrome("Racecar"));
        System.out.println("Java: " + isPalindrome("Java"));
    }

    private static String reverse(String text) {
        StringBuilder str = new StringBuilder();
        for (int i = text.length() - 1; i >= 0; i--) {
            str.append(text.charAt(i));
        }
        return str.toString();
    }

    private static boolean isPalindrome(String text) {
        return text.equalsIgnoreCase(reverse(text));
    }
}
