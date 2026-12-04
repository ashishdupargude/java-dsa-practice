public class LastOccurrence {

    public static int findLast(String str, char ch, int idx) {

        // Base condition
        if (str == null || idx == str.length()) {
            return -1;
        }

        // Recursive call (search the rest of the string first)
        int restIdx = findLast(str, ch, idx + 1);

        // Check current character (only if not already found later)
        if (restIdx != -1) {
            return restIdx;
        }
        return (str.charAt(idx) == ch) ? idx : -1;
    }

    public static void main(String[] args) {

        String str = "programming";
        char ch = 'g';

        System.out.println("Last occurrence: "
                + findLast(str, ch, 0));
    }
}