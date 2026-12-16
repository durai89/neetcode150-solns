package org.neetcode;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> sumMap = new HashMap<>();
        for (int i=0; i < nums.length; i++) {
            if (sumMap.containsKey(nums[i])) {
                return new int[]{sumMap.get(nums[i]),i};
            }
            sumMap.put(target - nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(twoSum(new int[]{3, 4, 5, 6}, 7)));
        System.out.println(Arrays.toString(twoSum(new int[]{4, 5, 6}, 10)));
        System.out.println(Arrays.toString(twoSum(new int[]{5, 5}, 10)));


    }
}
