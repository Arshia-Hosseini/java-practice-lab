package Array1;

public class MaxConsecutiveOnes {
    public int findMaxConsecutiveOnes(int[] nums) {

        int h = 0;
        int counter = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                if (counter > h) {
                    h = counter;
                }
                counter = 0;
            } else {
                counter++;
            }
        }

        return Math.max(h, counter);

    }
}
