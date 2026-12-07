package LeetCode75ProblemsPack;

/*
You are given an integer array nums consisting of n elements, and an integer k.
Find a contiguous subarray whose length is equal to k that has the maximum average value and return this value.
Any answer with a calculation error less than 10-5 will be accepted.
Example 1:
Input:
int[] nums = new int[]{1, 12, -5, -6, 50, 3};
int k = 4;
Output: 12.75000
Explanation: Maximum average is (12 - 5 - 6 + 50) / 4 = 51 / 4 = 12.75
Example 2:
Input:
int[] nums = new int[]{5};
int k = 1;
Output: 5.00000

 */
public class MaximumAverageSubarrayI {
    public static double findMaxAverage(int[] nums, int k) {

        long sum = 0;
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        long highestSum = sum;

        for (int start = 1; start <= nums.length - k; start++) {
            sum -= nums[start - 1];
            sum += nums[start + k - 1];
            highestSum = Math.max(highestSum, sum);
        }

        return (double)highestSum / k;
    }

    public static void main(String[] args) {
        int[] nums = new int[]{1, 12, -5, -6, 50, 3};
        int k = 4;
        System.out.println(MaximumAverageSubarrayI.findMaxAverage(nums, 4));

    }

}
