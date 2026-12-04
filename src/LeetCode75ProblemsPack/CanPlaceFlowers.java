package LeetCode75ProblemsPack;

import java.util.Arrays;

public class CanPlaceFlowers {

    public static boolean canPlaceFlowers(int[] flowerbed, int n) {
        if (n == 0) return true;

        if (Arrays.stream(flowerbed).noneMatch(x -> x == 0)) {
            return false;
        }

        int counter = n;
        for (int i = 0; i < flowerbed.length; i++) {
            if (flowerbed[i] == 0) {
                if ((i == 0 || flowerbed[i - 1] == 0)
                        && (i == flowerbed.length - 1 || flowerbed[i + 1] == 0)
                        && counter > 0) {
                    flowerbed[i] = 1;
                    counter--;
                }
            }
        }
        return counter == 0;
    }

    public static void main(String[] args) {

        int[] flowerbed = new int[]{1, 0, 0, 0, 1};
        int n = 1;

        System.out.println(CanPlaceFlowers.canPlaceFlowers(flowerbed,n));

    }
}
