package org.neetcode;

import java.util.HashMap;
import java.util.Map;

public class LongSubstrWithNoRepeatChars {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> idxMap = new HashMap<>();
        int l = 0, maxSeq = 0;

        for (int r=0; r < s.length(); r++) {
            if (idxMap.containsKey(s.charAt(r))) {
                l = Math.max(idxMap.get(s.charAt(r)) + 1, l);
            }
            idxMap.put(s.charAt(r), r);
            maxSeq = Math.max(maxSeq, r - l + 1);
        }
        return maxSeq;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("zxyzxyz"));
        System.out.println(lengthOfLongestSubstring("xxxx"));
    }
}
