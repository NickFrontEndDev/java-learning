package month1_week2;

public class Task7MaskCard {
    public static void main(String[] args) {
        System.out.println(maskCard("1234567812345678"));
        System.out.println(maskCard("1234 5678 9012 3456"));
        System.out.println(maskCard("123"));
    }

    private static String maskCard(String text) {
        StringBuilder str = new StringBuilder();
        String reversedText = Task6ReverseAndPalindrome.reverse(text.replace(" ", ""));
        for (int i = 0; i < reversedText.length(); i++) {
            if (i < 4) {
                str.append(reversedText.charAt(i));
            } else {
                str.append("*");
            }
        }
        return str.reverse().toString();
    }
}
