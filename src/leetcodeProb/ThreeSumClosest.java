package leetcodeProb;

import java.util.Arrays;

public class ThreeSumClosest {

    public int threeSumClosest(int[] nums, int target) {
        Arrays.sort(nums);

        int closestSum = nums[0] + nums[1] + nums[2];

        for (int i = 0; i < nums.length - 2; i++) {
            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];

                if (Math.abs(target - sum) < Math.abs(target - closestSum)) {
                    closestSum = sum;
                }

                if (sum == target) {
                    return sum;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return closestSum;
    }

    public static void main(String[] args) {
        ThreeSumClosest solution = new ThreeSumClosest();

        // Example 1: expected 2 (-1 + 2 + 1 = 2)
        int[] nums1 = {-1, 2, 1, -4};
        int target1 = 1;
        System.out.println("Test 1 -> Output: " + solution.threeSumClosest(nums1, target1) + " | Expected: 2");

        // Example 2: expected 0 (0 + 0 + 0 = 0)
        int[] nums2 = {0, 0, 0};
        int target2 = 1;
        System.out.println("Test 2 -> Output: " + solution.threeSumClosest(nums2, target2) + " | Expected: 0");

        // Example 3: negative target
        int[] nums3 = {1, 1, 1, 0};
        int target3 = -100;
        System.out.println("Test 3 -> Output: " + solution.threeSumClosest(nums3, target3) + " | Expected: 2");

        // Example 4: duplicate & negative values
        int[] nums4 = {4, 0, 5, -5, 3, 3, 0, -4, -5};
        int target4 = -2;
        System.out.println("Test 4 -> Output: " + solution.threeSumClosest(nums4, target4) + " | Expected: -2");
    }
}