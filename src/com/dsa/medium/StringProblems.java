package com.dsa.medium;

public class StringProblems {

    public static void main(String[] args) {
        String p = "(()())()";

        String s = removeOuterMostParenthesis(p);

        System.out.println(s);

        System.out.println(maxDepth(s));

        System.out.println(maxDepth("(3 + (3 * (34 / 7) - 1))"));

        System.out.println(stringToInt(" -130"));

        System.out.println(romanToInt("XLII"));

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

        int total = 0;
        boolean isNegative = false;
        for(char ch: s.toCharArray()) {
            if (ch == ' ') {
                continue;
            }
           else if (ch == '-') {
               isNegative = true;
           }

           else {
               total = total * 10 + (ch - '0');
           }
        }

        return isNegative ? -1 * total : total;
    }


}
