package LeetCode75ProblemsPack;

public class IsSubsequence {
    public static boolean isSubsequence(String s, String t) {

        int next = 0;

        for (int i = 0; i < t.length() && next < s.length(); i++) {
            if (t.charAt(i) == s.charAt(next)) {
                next++;
            }
        }
        return next == s.length();
    }

    public static void main(String[] args) {
        String s = "abc";
        String t = "ahbgdc";

        String g = "axc";
        String b = "ahbgdc";

        System.out.println(IsSubsequence.isSubsequence(s, t));
        System.out.println(IsSubsequence.isSubsequence(g, b));

    }
}
