package Arrays;

import java.util.HashMap;
import java.util.Map;

/**
 * LeetCode 532: K-diff Pairs in an Array
 * URL: https://leetcode.com/problems/k-diff-pairs-in-an-array/
 * Difficulty: Medium
 *
 * Approach: Frequency HashMap
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class KDiffPairs {

    public int findPairs(int[] nums, int k) {
        if (nums == null || nums.length == 0 || k < 0) {
            return 0;
        }

        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        int count = 0;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int val = entry.getKey();
            if (k == 0) {
                if (entry.getValue() >= 2) {
                    count++;
                }
            } else {
                if (freq.containsKey(val + k)) {
                    count++;
                }
            }
        }

        return count;
    }

    public static void main(String[] args) {
        KDiffPairs solver = new KDiffPairs();
        System.out.println("Pairs (Expected: 2): " + solver.findPairs(new int[]{3, 1, 4, 1, 5}, 2));
        System.out.println("Pairs (Expected: 4): " + solver.findPairs(new int[]{1, 2, 3, 4, 5}, 1));
        System.out.println("Pairs (Expected: 1): " + solver.findPairs(new int[]{1, 3, 1, 5, 4}, 0));
    }
}
