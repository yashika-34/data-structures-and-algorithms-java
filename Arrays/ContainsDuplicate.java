package Arrays;

import java.util.HashSet;
import java.util.Set;

/**
 * LeetCode 217: Contains Duplicate
 * URL: https://leetcode.com/problems/contains-duplicate/
 * Difficulty: Easy
 *
 * Approach: HashSet seen elements check
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            if (!seen.add(num)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicate solver = new ContainsDuplicate();
        System.out.println("Result (Expected: true): " + solver.containsDuplicate(new int[]{1, 2, 3, 1}));
        System.out.println("Result (Expected: false): " + solver.containsDuplicate(new int[]{1, 2, 3, 4}));
    }
}
