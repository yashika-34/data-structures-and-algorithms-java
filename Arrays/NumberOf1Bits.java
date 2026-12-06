package Arrays;

/**
 * LeetCode 191: Number of 1 Bits
 * URL: https://leetcode.com/problems/number-of-1-bits/
 * Difficulty: Easy
 *
 * Approach: Brian Kernighan's Algorithm (n & (n - 1) clears lowest set bit)
 * Time Complexity: O(k) where k is the number of set bits (at most 32)
 * Space Complexity: O(1)
 */
public class NumberOf1Bits {

    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        NumberOf1Bits solver = new NumberOf1Bits();
        System.out.println("Set bits in 11 (Expected: 3): " + solver.hammingWeight(11));
        System.out.println("Set bits in 128 (Expected: 1): " + solver.hammingWeight(128));
        System.out.println("Set bits in 2147483645 (Expected: 30): " + solver.hammingWeight(2147483645));
    }
}
