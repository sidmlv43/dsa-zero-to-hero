package com.dsa.medium;

import java.util.HashMap;
import java.util.Map;

public class StringProblems {

    public static void main(String[] args) {
        String p = "(()())()";

        System.out.println("    -54".trim());

        String s = removeOuterMostParenthesis(p);

        System.out.println(s);

        System.out.println(maxDepth(s));

        System.out.println(maxDepth("(3 + (3 * (34 / 7) - 1))"));
        System.out.println("----");

        System.out.println(stringToInt("91283472332"));

        System.out.println(romanToInt("XLII"));

//        printAllSubstring("babad");
        System.out.println(longestPalindromeSubsequence("babad"));
        System.out.println(longestNonRepeatingSubsequence("aaabbcddd"));
        System.out.println(longestHomogenousSubsequence("aaabbcddd"));

        System.out.println(longestPalindromeSubsequenceOptimized("babad"));
    }


    public static String removeOuterMostParenthesis(String str) {
        int n = str.length();

        StringBuilder ans = new StringBuilder();

        int depth = 0;

        for (int i = 0; i < n; i++) {
            char brace = str.charAt(i);

            if (brace ==  '(') {
                if (depth > 0) {
                    ans.append(brace);
                }
                depth++;
            } else if (brace == ')') {
                depth--;
                if (depth > 0) {
                    ans.append(brace);
                }

            }
        }

        return ans.toString();
    }


    public static int maxDepth(String expression) {
        int n = expression.length();

        int maxDepth = 0;
        int depth = 0;

        for (int i = 0; i < n; i++) {


            char ch = expression.charAt(i);

            if (ch == '(') {
                depth++;
            }

            else if (ch == ')') {
                depth--;
            }

            if (depth > maxDepth) {
                maxDepth = depth;
            }
        }

        return maxDepth;

    }


    public static int romanToInt(String roman) {
        int n = roman.length();

        int total = 0;

        for (int i = 0; i < n; i++) {
            int currentVal = getValue(roman.charAt(i));

            if (i + 1 < n && currentVal < getValue(roman.charAt(i + 1))) {
                total -= currentVal;
            }
            else {
                total += currentVal;
            }
        }

        return total;
    }

    private static int getValue(char ch) {
        return switch (ch) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> 0;
        };
    }


    public static int stringToInt(String s) {
        int n = s.length();

        int i = 0;
        int total = 0;
        // skip all the white space in starting
        while (s.charAt(i) == ' ') {
            i++;
        }

        boolean isNegative = false;

        if (i < n && (s.charAt(i) == '-' || s.charAt(i) == '+')) {
            isNegative = (s.charAt(i++) == '-');
        }

        while (i < n && isNum(s.charAt(i))) {
            int digit = s.charAt(i) - '0';
            if (total > (Integer.MAX_VALUE - digit) / 10) {
                return isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            total = total * 10 + digit;
            i++;
        }

        return isNegative ? -1 * total : total;
    }

    private static boolean isNum(char ch) {
        return ch >= '0' && ch <= '9';
    }



    public static void printAllSubstring(String s) {
        int n = s.length();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                System.out.println(s.substring(i, j));
            }
            System.out.println();
        }
    }


    public static String longestPalindromeSubsequence(String s) {
        int n = s.length();
        String ans = "";
        int longestLen = 0;
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                String substring = s.substring(i, j + 1);
                if (isPalindrome(substring) && substring.length() > longestLen) {
                    ans = substring;
                    longestLen = substring.length();
                }
            }
        }

        return ans;

    }

    private static boolean isPalindrome(String s) {
        int n = s.length();

        int low = 0, high = n - 1;

        while (low < high) {
            if (s.charAt(low) != s.charAt(high)) {
                return false;
            }
            low++;
            high--;
        }

        return true;
    }



    public static String longestNonRepeatingSubsequence(String s) {
        int n = s.length();
        Map<Character, Integer> charIndex = new HashMap<>();
        int left = 0, maxLength = 0, bestStart = 0;

        for (int right = 0; right < n; right++) {
            char currentChar = s.charAt(right);


            if (charIndex.containsKey(currentChar) && charIndex.get(currentChar) >= left) {
                left = charIndex.get(currentChar) + 1;
            }

            charIndex.put(currentChar, right);

            if (right - left + 1 > maxLength) {
                maxLength = right - left + 1;
                bestStart = left;
            }

        }
        return s.substring(bestStart, bestStart + maxLength);

    }

    public static String longestHomogenousSubsequence(String s) {
        if (s == null || s.isEmpty()) return "";
        int n = s.length();
        int maxLength = 1;
        int currentLength = 1;
        int bestStart = 0;

        for (int i = 1; i < n; i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                currentLength++;
            }
            else {
                currentLength = 1;
            }

            if (currentLength > maxLength) {
                bestStart = i - currentLength + 1;
                maxLength = currentLength;
            }
        }

        return s.substring(bestStart, bestStart + maxLength);
    }


    public static String longestPalindromeSubsequenceOptimized(String s) {
        int n = s.length();
        String res = "";
        int resLen = 0;

        for (int i = 0; i < n; i++) {
            int left = i, right = i;

            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
            if (right - left + 1 > resLen) {
                    res = s.substring(left, right + 1);
                    resLen = right - left + 1;
                }
                left--;
                right++;
            }

            left = i; right = i + 1;

            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {

                if (right - left + 1 > resLen) {
                    res = s.substring(left, right + 1);
                    resLen = right - left + 1;
                }
                left--;
                right++;
            }

        }

        return res;

    }

}
