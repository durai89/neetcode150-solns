package org.neetcode;

import java.util.Map;
import java.util.Stack;

public class ValidParentheses {

    public static boolean isValid(String s) {
        Map<Character, Character> paranthesisMap = Map.of('[', ']', '{', '}', '(', ')');
        Stack<Character> requiredClosingParan = new Stack<>();
        for (int i=0; i < s.length(); i++) {
            if (paranthesisMap.containsKey(s.charAt(i))) {
                requiredClosingParan.push(paranthesisMap.get(s.charAt(i)));
            } else if (!requiredClosingParan.isEmpty() && requiredClosingParan.peek() == s.charAt(i)) {
                requiredClosingParan.pop();
            } else {
                return false;
            }
        }
        return requiredClosingParan.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(ValidParentheses.isValid("[]"));
        System.out.println(ValidParentheses.isValid("([{}])"));
        System.out.println(ValidParentheses.isValid("[(])"));
    }
}
