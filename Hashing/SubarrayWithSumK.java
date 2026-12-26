// Problem: Given an array of integers and an integer K,
// count the total number of contiguous subarrays
// whose sum is equal to K.

import java.util.HashMap;

public class SubarrayWithSumK {
    public static void main(String args[]) {
        int arr[] = { 10, 2, -2, -20, 10 };
        int k = -10;

        HashMap<Integer, Integer> hmap = new HashMap<>();

        hmap.put(0, 1); // Initialize (0, 1) to handle subarrays starting from index 0.
                        // 0 = Initial prefix sum.
                        // 1 = Frequency of the initial prefix sum.

        int sum = 0;
        int ans = 0;
        for (int j = 0; j < arr.length; j++) {
            sum += arr[j];
            if (hmap.containsKey(sum - k)) {
                ans += hmap.get(sum - k);
            }
            hmap.put(sum, hmap.getOrDefault(sum, 0) + 1);

        }

        System.out.println(ans);
    }

}
