package com.dsa.medium;

import java.util.Arrays;

public class BinarySearchProblems {

    public static void main(String[] args) {
        int[] nums = {4, 6, 7, 8, 10};
        int key = 8;

        System.out.println(binarySearch(nums, key));

        System.out.println(lowerBound(nums, 5));

        int[] sorted = {1, 3, 5, 5, 7, 9, 9, 10, 10};

        System.out.println(findLastOccurrence(sorted, 9));
        System.out.println(findFirstOccurrence(sorted, 9));

        int[] rotated = {3, 4, 5, 6, 1, 2};

        System.out.println(searchInRotatedSortedArray(rotated, 2));

        System.out.println(findMinInRotatedSortedArray(rotated));

//        int[] numbers = {1, 2, 2, 3, 3};

        System.out.println(findSquareRoot(49));
        System.out.println(findSquareRoot(37));
        System.out.println(findSquareRoot(36));

        System.out.println(nthRoot(27, 3));
        System.out.println(nthRoot(30, 3));
        System.out.println(Math.pow(4, 2));


        int[] peak = {3, 4, 5, 6, 7, 1, 2};


        System.out.println(findPeakElement(peak));

    }

    public static int binarySearch(int[] arr, int key) {
        int n = arr.length;

        int low = 0, high = n - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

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


    public static int findLowerBound(int[] arr, int key) {

        int n = arr.length;

        for (int i = 0; i < n; i++) {
            if (arr[i] >= key) {
                return i;
            }
        }

        return n;
    }



    public static int lowerBound(int[] arr, int key) {
        int n = arr.length;

        int low = 0, high = n - 1;
        int ans = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] >= key) {
                ans = mid;
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return ans;
    }


    public static int findLastOccurrence(int[] arr, int key) {
        int n = arr.length;

        int low = 0, high = n - 1;

        int lastIndex = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                lastIndex = mid;
                low = mid + 1;
            }

            else if (arr[mid] > key) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }

        }

        return lastIndex;
    }

    public static int findFirstOccurrence(int[] arr, int key) {
        int n = arr.length;

        int low = 0, high = n - 1;
        int ans = -1;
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


    public static int searchInRotatedSortedArray(int[] arr, int key) {
        int n = arr.length;
        int low = 0, high = n - 1;


        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == key) {
                return mid;
            }


            if (arr[low] <= arr[mid]) {
                if (arr[low] <= key && key < arr[mid]) {
                    high = mid - 1;
                }
                else {
                    low = mid + 1;
                }
            }

            else {
                if (arr[mid] < key && key <= arr[high]) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        }

        return -1;
    }


    public static int findMinInRotatedSortedArray(int[] arr) {
        int n = arr.length;

        int low = 0, high = n -1;

        int min = Integer.MAX_VALUE;


        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < min) {
                min = arr[mid];
            }

            if (arr[low] <= arr[mid]) {
               if (arr[low] <= min && min < arr[mid]) {
                   high = mid - 1;
               }

               else {
                   low = mid + 1;
               }
            }

            else {
                if (arr[mid] < min && min <= arr[high]) {
                    low = mid + 1;
                }
                else {
                    high = mid - 1;
                }
            }
        }
        return min;
    }


    //   TODO
//    public static int findSingleElement(int[] arr, int low, int high)  {
//
//
//        if (low > high) {
//            return Integer.MIN_VALUE;
//        }
//
//        int mid = low + (high - low) / 2;
//
//        if (arr[mid] != arr[mid - 1] && arr[mid] != arr[mid + 1])
//        {
//            return mid;
//        }
//
//        int singleElement1 = findSingleElement(arr, low, mid - 2);
//        int singleElement2 = findSingleElement(arr, mid + 2, high);
//
//        if (singleElement1 != Integer.MIN_VALUE) return singleElement1;
//
//        return singleElement2;
//    }



    public static int findSquareRoot(int n) {

        int low = 0, high = n;

        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (mid * mid <= n) {
                ans = mid;
            }

            if (mid * mid > n) {
                high = mid - 1;
            }

            else {
                low = mid + 1;
            }
        }

        return ans;

    }



    public static int nthRoot(int x, int root) {

        int low = 0, high = x;
        int ans = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            int candidate = (int)(Math.pow(mid, root));

            if (candidate <= x) {
                ans = mid;
            }

            if (candidate > x) {
                high = mid - 1;
            }
            else  {
                low = mid + 1;
            }
        }

        return ans;
    }


    public static int findPeakElement(int[] arr) {
        int n = arr.length;

        int low = 0, high = n - 1;


        while (low <= high) {


            int mid = low + (high - low) / 2;
            if (mid == 0) {
                if (n == 1 || arr[mid] > arr[mid + 1]) {
                    return arr[mid];
                }
                low = mid + 1;
            }

            else if (mid == n - 1) {
                if (arr[mid] > arr[mid - 1]) {
                    return arr[mid];
                }
                high = mid - 1;
            }

           else if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
                return arr[mid];
            }

           else if (arr[low] < arr[mid]) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

     return -1;
    }

}
