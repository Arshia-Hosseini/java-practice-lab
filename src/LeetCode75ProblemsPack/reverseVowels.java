package LeetCode75ProblemsPack;


public class reverseVowels {
    public static String ReverseVowels(String s) {

        if (s.isEmpty()) return "";

        String vowels = "aeiouAEIOU";
        char[] words = s.toCharArray();

        int j = s.length() - 1;
        int i = 0;

        while (i < j) {
            if (vowels.indexOf(words[i]) == -1) {
                i++;
                continue;
            }
            if (vowels.indexOf(words[j]) == -1) {
                j--;
                continue;
            }
            char temp = words[i];
            words[i] = words[j];
            words[j] = temp;

            i++;
            j--;

        }
        return new String(words);
}

public static void main(String[] args) {
    String s = "IceCreAm";
    System.out.println(ReverseVowels(s));
}
}
