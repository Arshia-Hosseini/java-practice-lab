package LeetCode75ProblemsPack;

import java.util.ArrayList;
import java.util.List;

/*
Given a string s and an integer k, return the maximum number of vowel letters in any substring of s with length k.
Vowel letters in English are 'a', 'e', 'i', 'o', and 'u'.
Example 1:
Input:
String s = "abciiidef";
int k = 3;
Output: 3
Explanation: The substring "iii" contains 3 vowel letters.
Example 2:
Input:
String s = "aeiou";
int k = 2;
Output: 2
Explanation: Any substring of length 2 contains 2 vowels.
 */
public class MaximumNumberOfVowelsInaSubstring {

    public int maxVowels(String s, int k) {

        int count = 0;
        for(int i =0;i<k;i++){
           if( isVowel(s.charAt(i))) count++;
        }
        int highest = count;

        for(int start = k;start<s.length() && highest<k;start++){
            if (isVowel(s.charAt(start - k))) {
                count--;
            }
            if (isVowel(s.charAt(start))) {
                count++;
            }
            highest = Math.max(highest, count);

        }

        return highest;

    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) >= 0;
    }
}
