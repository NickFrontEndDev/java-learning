package month1_week2;

public class WordsCounter {
    public static void main(String[] args) {
        System.out.println(countWords("Hello Java!"));
        System.out.println(countWords("Hello   Java!"));
        System.out.println(countWords("Hello - Java!"));
        System.out.println(countWords(""));
        System.out.println(countWords("   "));
        System.out.println(countWords("Hello,Java"));
        System.out.println(countWords("-Java-"));
        System.out.println(countWords("(Hello) world"));
    }

    private static int countWords(String text) {
        int words = 0;
        text = text.trim();

        for (int i = 0; i < text.length(); i++) {
            if (Character.isLetter(text.charAt(i))) {
                if (i == 0 || text.charAt(i - 1) == ' ' || !Character.isLetter(text.charAt(i - 1))) {
                    words++;
                }
            }
        }

        return words;
    }
}
