public class FirstOccurrence {

    public static int findFirst(String str, char ch, int idx) {

        // Base condition: reached end of string, character not found
        if (idx == str.length()) {
            return -1;
        }

        // Check current character
        if (str.charAt(idx) == ch) {
            return idx;
        }

        // Recursive call: move to next index
        return findFirst(str, ch, idx + 1);
    }

    public static void main(String[] args) {

        String str = "programming";
        char ch = 'g';

        System.out.println("First occurrence: "
                + findFirst(str, ch, 0));
    }
}