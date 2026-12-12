public class StringCombinations {

    public static void printCombinations(
            String str, int idx, String combination) {

        // Base condition
        if (idx == str.length()) {

            // Print combination if it is not empty
            if (!combination.isEmpty()) {
                System.out.println(combination);
            }

            return;
        }

        // Choice 1: Include current character
        printCombinations(str, idx + 1, combination + str.charAt(idx));

        // Choice 2: Exclude current character
        printCombinations(str, idx + 1, combination);
    }

    public static void main(String[] args) {

        String str = "ABC";

        printCombinations(str, 0, "");
    }
}