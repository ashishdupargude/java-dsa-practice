public class Permutationsss {

    public static void printPermutations(
            String str, String permutation) {

        // Base condition: no remaining characters to place
        if (str.isEmpty()) {
            System.out.println(permutation);
            return;
        }

        // Loop through the string
        for (int i = 0; i < str.length(); i++) {

            // Select a character
            char currChar = str.charAt(i);

            // Remove selected character to form remaining string
            String remaining = str.substring(0, i) + str.substring(i + 1);

            // Recursive call with updated remaining string and permutation
            printPermutations(remaining, permutation + currChar);

            // Backtracking happens implicitly because `str` and `permutation`
            // are immutable Strings; each call gets its own unmutated values
            // when returning to the next loop iteration.
        }
    }

    public static void main(String[] args) {

        String str = "ABC";

        printPermutations(str, "");
    }
}