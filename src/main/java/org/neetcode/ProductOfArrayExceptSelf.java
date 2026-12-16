package org.neetcode;

import java.util.Arrays;

public class ProductOfArrayExceptSelf {

    public static int[] productExceptSelf(int[] nums) {
        int[] productLeftSoFar = new int[nums.length];
        int[] productRightSoFar = new int[nums.length];

        int leftProduct = 1, rightProduct = 1;
        for (int i=0; i < nums.length; i++) {
            productLeftSoFar[i] = leftProduct;
            productRightSoFar[nums.length - i - 1] = rightProduct;
            leftProduct *= nums[i];
            rightProduct *= nums[nums.length - i - 1];
        }

        int[] result = new int[nums.length];
        for (int i=0; i < productLeftSoFar.length; i++) {
            result[i] = productLeftSoFar[i] * productRightSoFar[i];
        }

        return result;
     }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(productExceptSelf(new int[]{1, 2, 4, 6})));

        System.out.println(Arrays.toString(productExceptSelf(new int[]{-1, 0, 1, 2, 3})));

    }
}
