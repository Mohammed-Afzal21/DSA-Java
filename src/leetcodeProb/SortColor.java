package leetcodeProb;

import java.util.Arrays;

public class SortColor {

    public void sortColors(int[] nums) {
        int low = 0;
        int mid = 0;
        int high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(nums, low, mid);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else { // nums[mid] == 2
                swap(nums, mid, high);
                high--;
            }
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void main(String[] args) {
        SortColor solution = new SortColor();

        // Example 1: expected [0, 0, 1, 1, 2, 2]
        int[] nums1 = {2, 0, 2, 1, 1, 0};
        solution.sortColors(nums1);
        System.out.println("Test 1 -> Output: " + Arrays.toString(nums1) + " | Expected: [0, 0, 1, 1, 2, 2]");

        // Example 2: expected [0, 1, 2]
        int[] nums2 = {2, 0, 1};
        solution.sortColors(nums2);
        System.out.println("Test 2 -> Output: " + Arrays.toString(nums2) + " | Expected: [0, 1, 2]");

        // Example 3: single element
        int[] nums3 = {1};
        solution.sortColors(nums3);
        System.out.println("Test 3 -> Output: " + Arrays.toString(nums3) + " | Expected: [1]");

        // Example 4: all twos
        int[] nums4 = {2, 2, 2};
        solution.sortColors(nums4);
        System.out.println("Test 4 -> Output: " + Arrays.toString(nums4) + " | Expected: [2, 2, 2]");
    }
}