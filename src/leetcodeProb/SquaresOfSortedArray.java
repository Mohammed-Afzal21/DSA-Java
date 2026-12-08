package leetcodeProb;

import java.util.Arrays;

public class SquaresOfSortedArray {

    public static void main(String[] args) {

        int[] nums = {-4, -1, 0, 3, 10};

        int left = 0;
        int right = nums.length - 1;
        int index = nums.length - 1;

        int[] result = new int[nums.length];

        while (left <= right) {

            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            if (leftSquare > rightSquare) {
                result[index] = leftSquare;
                left++;
            } else {
                result[index] = rightSquare;
                right--;
            }

            index--;
        }

        System.out.println(Arrays.toString(result));
    }
}