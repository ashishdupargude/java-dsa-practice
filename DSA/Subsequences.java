public class Subsequences {

    public static void findSubsequences(
            String str, String ans, int idx) {

        // Base condition: all characters are decided, print the subsequence
        if (idx == str.length()) {
            if (ans.length() == 0) {
                System.out.println("Empty");
            } else {
                System.out.println(ans);
            }
            return;
        }

        // Include current character
        findSubsequences(str, ans + str.charAt(idx), idx + 1);

        // Exclude current character
        findSubsequences(str, ans, idx + 1);
    }

    public static void main(String[] args) {

        String str = "ABC";

        findSubsequences(str, "", 0);
    }
}
