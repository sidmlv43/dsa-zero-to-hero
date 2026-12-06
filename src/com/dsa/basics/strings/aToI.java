package com.dsa.basics.strings;

public class aToI {
    public static void main(String[] args) {
        String s = "  -80182038102831083293";
        System.out.println(stringToInt(s));
        System.out.println(Integer.MIN_VALUE);

        System.out.println(areNumbersAscending("hello world 5 x 5"));
    }

    public static int stringToInt(String s) {
        int n = s.length();

        int i = 0;

        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        boolean isNegative = false;

        if (i < n && s.charAt(i) == '-' || s.charAt(i) == '+') {
            isNegative = s.charAt(i) == '-';
            i++;
        }

        int total = 0;

        while (i < n && isNum(s.charAt(i))) {
            int digit = s.charAt(i) - '0';
            //check overflow
            if (total > (Integer.MAX_VALUE - digit) / 10) {
                return isNegative ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            }
            total = total * 10 + digit;
            i++;
        }

        return isNegative ? -1 * total : total;
    }

    public static boolean isNum(char ch) {
        return ch >= '0' && ch <= '9';
    }

    public static boolean areNumbersAscending(String s) {
        int n = s.length();
        int i = 0;

        int previousNum = Integer.MIN_VALUE;




        while (i < n) {

            int num = 0;
            if (isNum(s.charAt(i))) {
                while (i < n && isNum(s.charAt(i))) {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }

                System.out.println("i - " + i);
                System.out.println("prev = " + previousNum);
                if (previousNum >= num) {
                    return false;
                }
                else {
                    previousNum = num;
                }
            }
            i++;
        }


        return true;
    }


}
