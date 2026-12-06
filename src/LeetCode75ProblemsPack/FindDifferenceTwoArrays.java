package LeetCode75ProblemsPack;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/*
Find the Difference of Two Arrays

answer[0] is a list of all distinct integers in nums1 which are not present in nums2.
answer[1] is a list of all distinct integers in nums2 which are not present in nums1.
Note that the integers in the lists may be returned in any order.
 */
public class FindDifferenceTwoArrays {
    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {

        Set<Integer> set1 = new HashSet<>();
        Set<Integer> set2 = new HashSet<>();

        for (int i : nums1) {
            set1.add(i);
        }
        for (int i : nums2) {
            set2.add(i);
        }
        List<Integer> result1 = new ArrayList<>();
        List<Integer> result2 = new ArrayList<>();

        for (int i : set1) {
            if (!set2.contains(i)) {
                result1.add(i);
            }
        }
        for (int i : set2) {
            if (!set1.contains(i)) {
                result2.add(i);
            }
        }





        return List.of(result1,result2);

    }

    public static void main(String[] args) {
        int[] nums1 = new int[]{1, 2, 3};
        int[] nums2 = new int[]{2, 4, 6};

        System.out.println( FindDifferenceTwoArrays.findDifference(nums1, nums2));
    }
}
