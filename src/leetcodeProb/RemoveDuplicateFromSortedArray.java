package leetcodeProb;

import java.util.Arrays;

public class RemoveDuplicateFromSortedArray {
    public static void main(String[] args) {
        int[] nums = {1,1,2,2,3};
        int slow = 0;
        int fast = 1;

        while(fast < nums.length){
            if(nums[fast] != nums[slow]){
                slow++;
                nums[slow] = nums[fast];
            }
         fast++;
        }
        int k = slow + 1;
        System.out.println("Array: " + Arrays.toString(Arrays.copyOf(nums, k)));
        System.out.println("Unique count: " + k);

    }

}
