package LeetCode75ProblemsPack;
import java.util.Arrays;

public class MoveZeroes {
    /*
    Given an integer array nums, move all 0's to the end of it while maintaining the relative order of the non-zero elements.
    Note that you must do this in-place without making a copy of the array.
     */

    public static void moveZeroes(int[] nums) {

        int left = 0;

        for (int right = 0; right < nums.length; right++) {

            if (nums[right] != 0) {

                if (left != right) {
                    int temp = nums[left];
                    nums[left] = nums[right];
                    nums[right] = temp;
                }

                left++;
            }
        }

    }

    public static void main(String[] args) {
        int[] nums = new int[]{3,0,3,2,0,0,1,7};
        moveZeroes(nums);
        System.out.println(Arrays.toString(nums));
    }
}
