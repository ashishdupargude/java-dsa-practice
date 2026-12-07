public class Subsets {

    public static void findSubsets(
            String str, String ans, int idx) {

        // Base condition: all characters are decided, print one subset
        if (idx == str.length()) {
            if (ans.length() == 0) {
                System.out.println("Empty");
            } else {
                System.out.println(ans);
            }
            return;
        }

        // Include current character
        findSubsets(str, ans + str.charAt(idx), idx + 1);

        // Exclude current character
        findSubsets(str, ans, idx + 1);
    }

    public static void main(String[] args) {

        String str = "ABC";

        findSubsets(str, "", 0);
    }
}