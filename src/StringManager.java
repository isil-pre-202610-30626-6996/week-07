public class StringManager {

    public static String reverseString(String text) {

        String reversedText = "";

        for (int i=0; i < text.length(); i++) {
            reversedText = text.charAt(i) + reversedText;
        }

        return reversedText;
    }

    public static int countCharacterAt(String text, Character character) {
        int count = 0;

        for (int i=0; i < text.length(); i++) {
            if (text.charAt(i) == character) count++;
        }
        return count;
    }
    
}
