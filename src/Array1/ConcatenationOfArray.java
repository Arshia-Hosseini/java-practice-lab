package Array1;

import java.lang.reflect.Array;
import java.util.Arrays;

public class ConcatenationOfArray {
    public int[] getConcatenation1(int[] nums) {

        int newArraySize = nums.length * 2;
        int[] result = new int[newArraySize];
        int counter = 0;

        for (int i = 0; i < result.length; i++) {
            result[i] = nums[counter];
            counter++;
            if (counter == nums.length) {
                counter = 0;
            }
        }
        return result;
    }

    public int[] solutions2(int[] nums) {

        int[] b  = Arrays.copyOf(nums,2*nums.length);
       System.arraycopy(nums,0,b,nums.length,nums.length);
       return b;
    }


}
