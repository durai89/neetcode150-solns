package org.neetcode;

import java.util.*;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMap = new HashMap<>();
        for (String word: strs) {
            String sortedWord = getSortedWord(word);
            if (!anagramMap.containsKey(sortedWord)) {
                List<String> anagramWords = new ArrayList<>();
                anagramWords.add(word);
                anagramMap.put(sortedWord, anagramWords);
            } else {
                anagramMap.get(sortedWord).add(word);
            }
        }
        return new ArrayList<>(anagramMap.values());
    }

    private static String getSortedWord(String word) {
        char[] charArray = word.toCharArray();
        Arrays.sort(charArray);
        return new String(charArray);
    }

    public static void main(String[] args) {
        groupAnagrams(new String[]{"act","pots","tops","cat","stop","hat"})
                .forEach(System.out::println);

        System.out.println("--------------------------------------");

        groupAnagrams(new String[]{"x"})
                .forEach(System.out::println);

        System.out.println("--------------------------------------");

        groupAnagrams(new String[]{""})
                .forEach(System.out::println);

        System.out.println("--------------------------------------");

    }
}
