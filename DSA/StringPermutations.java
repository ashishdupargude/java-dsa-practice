public class StringPermutations {

    public static void printPermutations(
            String str, String permutation) {

        // Base condition
        // If str becomes empty, print permutation
        if (str.isEmpty()) {
            System.out.println(permutation);
            return;
        }

        // Pick each character one by one
        for (int i = 0; i < str.length(); i++) {

            // Get the current character
            char currChar = str.charAt(i);

            // Remove the selected character from str
            String remaining = str.substring(0, i) + str.substring(i + 1);

            // Recursive call with updated strings
            printPermutations(remaining, permutation + currChar);
        }
    }

    public static void main(String[] args) {

        String str = "ABC";

        printPermutations(str, "");
    }
}