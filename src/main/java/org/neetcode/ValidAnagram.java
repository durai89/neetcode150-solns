package org.neetcode;

import java.util.Arrays;

public class ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        char[] sCharArray = s.toCharArray();
        char[] tCharArray = t.toCharArray();

        Arrays.sort(sCharArray);
        Arrays.sort(tCharArray);

        String sortedS = new String(sCharArray);
        String sortedT = new String(tCharArray);

        return sortedS.equals(sortedT);
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("racecar", "carrace"));
        System.out.println(isAnagram("jar", "jam"));
    }
}
