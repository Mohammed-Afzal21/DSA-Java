package leetcodeProb;

import java.util.Arrays;
import java.util.HashMap;

public class TwoSum {
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 26;

        TwoSum obj = new TwoSum();
        int[] result = obj.twoSum(nums, target);

        System.out.println(Arrays.toString(result));
    }

    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(target - nums[i])) {
                return new int[]{
                        map.get(target - nums[i]), i};

            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }
}