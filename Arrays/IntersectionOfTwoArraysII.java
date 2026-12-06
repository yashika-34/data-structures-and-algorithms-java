package Arrays;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * LeetCode 350: Intersection of Two Arrays II
 * URL: https://leetcode.com/problems/intersection-of-two-arrays-ii/
 * Difficulty: Easy
 *
 * Approach: Frequency Map on smaller array
 * Time Complexity: O(n + m)
 * Space Complexity: O(min(n, m))
 */
public class IntersectionOfTwoArraysII {

    public int[] intersect(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return intersect(nums2, nums1);
        }

        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums1) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        List<Integer> res = new ArrayList<>();
        for (int num : nums2) {
            int count = freq.getOrDefault(num, 0);
            if (count > 0) {
                res.add(num);
                freq.put(num, count - 1);
            }
        }

        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); i++) {
            ans[i] = res.get(i);
        }
        return ans;
    }

    public static void main(String[] args) {
        IntersectionOfTwoArraysII solver = new IntersectionOfTwoArraysII();
        System.out.println("Result (Expected: [2, 2]): " + Arrays.toString(solver.intersect(new int[]{1, 2, 2, 1}, new int[]{2, 2})));
        System.out.println("Result (Expected: [4, 9]): " + Arrays.toString(solver.intersect(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4})));
    }
}
