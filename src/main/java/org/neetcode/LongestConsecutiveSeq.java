package org.neetcode;

import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSeq {

    public static int longestConsecutive(int[] nums) {
        Set<Integer> numsSet = new HashSet<>();
        for (Integer num: nums){
            numsSet.add(num);
        }

        int longestSeq = 0;
        for (int num : nums) {
            if (numsSet.contains(num - 1)) {
                continue;
            }
            int currSeq = 1, currNum = num;
            while (numsSet.contains(currNum + 1)) {
                currSeq++;
                currNum = currNum + 1;
            }
            longestSeq = Math.max(currSeq, longestSeq);
        }
        return longestSeq;
    }

    public static void main(String[] args) {
        assert 4 == longestConsecutive(new int[]{2,20,4,10,3,4,5});
        assert 7 == longestConsecutive(new int[]{0,3,2,5,4,6,1,1});

    }
}
