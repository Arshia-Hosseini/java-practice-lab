package LeetCode75ProblemsPack;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
Given an array of integers arr, return true if the number of occurrences of each value in the array is unique or false otherwise.
Example 1:

Input:
int[] arr = new int[]{1, 2, 2, 1, 1, 3};

Output: true
Explanation: The value 1 has 3 occurrences, 2 has 2 and 3 has 1. No two values have the same number of occurrences.
Example 2:

Input:
int[] arr = new int[]{1, 2};

Output: false
 */
public class UniqueNumberOfOccurrence {
    public static boolean uniqueOccurrences(int[] arr) {

        HashMap<Integer,Integer> counter = new HashMap<>();

        for(int i : arr){
            counter.put(i,counter.getOrDefault(i,0)+1);
        }


        HashSet<Integer> seenCounts = new HashSet<>();
        System.out.println(counter.toString());
        for (int count : counter.values()) {
            if (seenCounts.contains(count)) {
                return true; // This count already appeared
            }
            seenCounts.add(count);
        }

        return false;
    }

    public static void main(String[] args){
        int[] arr = new int[]{1,2,2,1,1,3};
        System.out.println(UniqueNumberOfOccurrence.uniqueOccurrences(arr));
    }
}
