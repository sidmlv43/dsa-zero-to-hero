package com.dsa.intermediate.hashing;

import java.util.*;

public class HashingProblems {

    public static void main(String[] args) {
        int[] n = {1, 2, 3, 6, 6, 7, 8, 9, 3, 10};
        System.out.println(longestConsecutiveSequence(n));
    }



    public static int longestConsecutiveSequence(int[] arr) {
        int n = arr.length;

        Set<Integer> set = new HashSet<>();

        for(int a: arr) {
            set.add(a);
        }

        int longest = 0;

        for (int i = 0; i < n; i++) {

            int currentNum  = arr[i];
            int count = 1;

            while (set.contains(currentNum + 1)) {
                currentNum++;
                count++;
            }

            if (count > longest) {
                longest = count;
            }
        }

        return longest;
    }

    

}
