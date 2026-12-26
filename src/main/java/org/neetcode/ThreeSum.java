package org.neetcode;

import java.util.*;

public class ThreeSum {
    //O(n2) => time
    //O(N) => space
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Set<List<Integer>> result = new HashSet<>();
        for (int i=0; i < nums.length; i++) {
            int target = -nums[i];
            Set<Integer> requiredNum = new HashSet<>();
            for (int j = i + 1; j < nums.length; j++) {
                if (requiredNum.contains(nums[j])) {
                    result.add(List.of(nums[i], nums[j], target - nums[j]));
                }
                requiredNum.add(target - nums[j]);
            }
        }
        return new ArrayList<>(result);
    }
}
