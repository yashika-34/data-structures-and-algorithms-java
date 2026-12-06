package Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 349: Intersection of Two Arrays
 * URL: https://leetcode.com/problems/intersection-of-two-arrays/
 * Difficulty: Easy
 *
 * Approach: Two HashSets for O(n + m) unique intersection
 * Time Complexity: O(n + m)
 * Space Complexity: O(n + m)
 */
public class IntersectionOfTwoArrays {

    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        for (int num : nums1) {
            set1.add(num);
        }

        Set<Integer> resultSet = new HashSet<>();
        for (int num : nums2) {
            if (set1.contains(num)) {
                resultSet.add(num);
            }
        }

        int[] result = new int[resultSet.size()];
        int idx = 0;
        for (int num : resultSet) {
            result[idx++] = num;
        }
        return result;
    }

    public static void main(String[] args) {
        IntersectionOfTwoArrays solver = new IntersectionOfTwoArrays();
        System.out.println("Result (Expected: [2]): " + Arrays.toString(solver.intersection(new int[]{1, 2, 2, 1}, new int[]{2, 2})));
        System.out.println("Result (Expected: [9, 4]): " + Arrays.toString(solver.intersection(new int[]{4, 9, 5}, new int[]{9, 4, 9, 8, 4})));
    }
}
