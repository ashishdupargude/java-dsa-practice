public class CountSubsequences {

    public static int countSubsequences(String str, int idx) {

        // Base condition: all characters are decided, this is 1 subsequence
        if (idx == str.length()) {
            return 1;
        }

        // Include current character
        int include = countSubsequences(str, idx + 1);

        // Exclude current character
        int exclude = countSubsequences(str, idx + 1);

        // Return total count
        return include + exclude;
    }

    public static void main(String[] args) {

        String str = "ABC";

        System.out.println(
            "Total subsequences: " +
            countSubsequences(str, 0)
        );
    }
}