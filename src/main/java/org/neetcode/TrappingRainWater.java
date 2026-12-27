package org.neetcode;

public class TrappingRainWater {

    public static int maxArea(int[] heights) {
        int l = 0, r = heights.length - 1;
        int maxVolume = Integer.MIN_VALUE;
        while (l < r) {
            int volume = (r - l) * Math.min(heights[l], heights[r]);
            maxVolume = Math.max(volume, maxVolume);
            if (heights[l] <= heights[r]) {
                l++;
            } else if (heights[l] > heights[r]) {
                r--;
            }
        }
        return maxVolume;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[]{1,7,2,5,4,7,3,6}));
        System.out.println(maxArea(new int[]{2, 2, 2}));
    }
}
