package com.dsa.medium;

import java.util.Arrays;

public class TwoDArrayBinarySearch {

    public static void main(String[] args) {
        int[] n = {-4, -3, 0, 1, 1, 4, 5, 6};

        System.out.println(firstOccurrence(n, 1));

        int[][] matrix = {
                {0, 0, 0, 1},
                {0, 1, 1, 1},
                {1, 1, 1, 1},
                {0, 0, 0, 0}
        };

        System.out.println(findRowWithMaximum1s(matrix, matrix.length, matrix[0].length));

        int[][] mtr = {
                {1, 2, 3},
                {4, 7, 10},
                {12, 14, 19}
        };

        System.out.println(Arrays.toString(binarySearchInTwoDimensionalArray(mtr, 3)));
    }


    private static int firstOccurrence(int[] arr, int key) {

        int n = arr.length;
        int low = 0, high = n - 1;

        int ans = - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                high = mid - 1;
                ans = mid;
            }
            else if (arr[mid] > key) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }

        }

        return ans;
    }



    public static int findRowWithMaximum1s(int[][] arr, int m, int n) {

        int maxCount = 0;
        int ans = -1;

        for (int i = 0; i < m; i++) {

            int[] row = arr[i];


            int count = n - firstOccurrence(row, 1);

            if (count > n ) {
                count = 0;
            }

            if (maxCount < count) {
                maxCount = count;
                ans = i;
            }

        }

        return ans;

    }



    private static int binarySearch(int[] arr, int key) {

        int n = arr.length;
        int low = 0, high = n - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                return mid;

            }

            else if (arr[mid] > key) {
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return -1;

    }

    public static int[] binarySearchInTwoDimensionalArray(int[][] arr, int target) {
        int m = arr.length, n = arr[0].length;

        int low = 0, high = m - 1;

        while (low <= high) {

            int midRowIdx = low + (high - low) / 2;
            int[] midRow = arr[midRowIdx];

            int res = binarySearch(midRow, target);


            if (res == - 1) {
                if (midRow[n - 1] > target) {
                    high = midRowIdx - 1;
                }
                else {
                    low = midRowIdx + 1;
                }
            }

            else {
                return new int[] {midRowIdx, res};
            }
        }

        return new int[] {-1, -1};

    }

}
