package org.neetcode;

import java.util.Arrays;

public class PermutationInString {

    public static boolean checkInclusion(String s1, String s2) {
        int k = s1.length();
        if (k > s2.length()) return false;

        int[] s1Chars = new int[26];
        int[] s2Chars = new int[26];

        for (int i = 0; i < k; i++) {
            s1Chars[s1.charAt(i) - 'a']++;
            s2Chars[s2.charAt(i) - 'a']++;
        }

        if (Arrays.equals(s1Chars, s2Chars)) return true;

        for (int i=k; i < s2.length(); i++) {
            s2Chars[s2.charAt(i) - 'a']++;
            s2Chars[s2.charAt(i - k) - 'a']--;
            if (Arrays.equals(s1Chars, s2Chars)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(checkInclusion("abc", "lecabee"));
        System.out.println(checkInclusion("abc", "lecaabee"));
    }
}
