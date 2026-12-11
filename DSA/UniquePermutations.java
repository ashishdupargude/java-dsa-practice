import java.util.HashSet;

public class UniquePermutations {

    public static void printUniquePermutations(
            String str, String permutation) {

        // Base condition
        if (str.isEmpty()) {
            System.out.println(permutation);
            return;
        }

        // Store characters already used at this level
        HashSet<Character> used = new HashSet<>();

        for (int i = 0; i < str.length(); i++) {

            char currChar = str.charAt(i);

            // Skip if this character is already used at the current recursion level
            if (used.contains(currChar)) {
                continue;
            }

            // Mark the character as used for subsequent iterations at this level
            used.add(currChar);

            // Remove selected character
            String remaining =
                    str.substring(0, i) + str.substring(i + 1);

            // Recursive call
            printUniquePermutations(
                    remaining, permutation + currChar);
        }
    }

    public static void main(String[] args) {

        String str = "AAB";

        printUniquePermutations(str, "");
    }
}