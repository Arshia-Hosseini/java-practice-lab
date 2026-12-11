package Array1;

public class ShuffleTheArray {
    public int[] shuffle(int[] nums, int n) {
        int[] result = new int[nums.length];
        for (int i = 0, j = n; i < n; i++, j++) {
            result[2 * i] = nums[i];
            result[2 * i + 1] = nums[j];
        }
        return result;
    }
}
