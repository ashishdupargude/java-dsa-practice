public class CountCharacter {

    public static int countChar(String str, char ch, int idx) {

        // Base condition: stop when index reaches the end of the string
        if (str == null || idx >= str.length()) {
            return 0;
        }

        // Check current character and add to recursive result
        int count = (str.charAt(idx) == ch) ? 1 : 0;

        // Recursive call for the next index
        return count + countChar(str, ch, idx + 1);
    }

    public static void main(String[] args) {

        String str = "programming";
        char ch = 'g';

        System.out.println("Count: " +
            countChar(str, ch, 0));
    }
}