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

    //O(n2) => time and O(1) => space
    public static List<List<Integer>> threeSumOptimized(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int l = i + 1, r = nums.length - 1;
            int target = -nums[i];
            while (l <  r) {
                if ((nums[l] + (nums[r]) == target)) {
                    result.add(List.of(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) {
                        l++;
                    }
                } else if ((nums[l] + nums[r]) < target) {
                    l++;
                } else {
                    r--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        List<List<Integer>> result = threeSumOptimized(new int[]{-1,0,1,2, -1,-4});
        for (List<Integer> res: result) {
           res.forEach(System.out::println);
           System.out.println("----------------");
        }
    }
}
