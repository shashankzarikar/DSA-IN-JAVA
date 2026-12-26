// Problem: Given an array of integers (positive, negative, and zero),
// find the length of the longest contiguous subarray whose sum is equal to zero.

import java.util.HashMap;

public class LargestSubarrayWithSumZero {
    public static void main(String args[]) {

        int arr[] = { 1, 2, -3, 3 };

        HashMap<Integer, Integer> hmap = new HashMap<>();

        int sum = 0;
        int maxLen = 0;

        hmap.put(0, -1); // when sum becomes actually zero again then subarray(0,j) is subarray with sum
                         // 0 to handle this base case we added this line

        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];
            if (hmap.containsKey(sum)) {
                int i = hmap.get(sum);
                int currLen = j - i;
                maxLen = Math.max(maxLen, currLen);
            } else {
                hmap.put(sum, j);
            }
        }

        System.out.println("Largest length of subbarray with sum zero is :" + maxLen);
    }

}
