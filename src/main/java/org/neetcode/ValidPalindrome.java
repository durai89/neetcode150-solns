package org.neetcode;

public class ValidPalindrome {

    public static boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !isAlphaNum(s.charAt(l))) {
                l++;
            }
            while (l < r && !isAlphaNum(s.charAt(r))) {
                r--;
            }
            if (Character.toLowerCase(s.charAt(l))  != Character.toLowerCase(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }
        return true;
    }

    private static boolean isAlphaNum(Character ch) {
        return Character.isAlphabetic(ch) || Character.isDigit(ch);
    }

    public static void main(String[] args) {
        System.out.println("Was it a car or a cat I saw? - isPalindrome: " + isPalindrome("Was it a car or a cat I saw?"));
        System.out.println("tab a cat - isPalindrome: " + isPalindrome("tab a cat"));

    }
}