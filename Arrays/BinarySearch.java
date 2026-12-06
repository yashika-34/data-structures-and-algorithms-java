package Arrays;

/**
 * LeetCode 704: Binary Search
 * URL: https://leetcode.com/problems/binary-search/
 * Difficulty: Easy
 *
 * Approach: Standard Iterative Binary Search
 * Time Complexity: O(log n)
 * Space Complexity: O(1)
 */
public class BinarySearch {

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        BinarySearch solver = new BinarySearch();
        System.out.println("Index of 9 (Expected: 4): " + solver.search(new int[]{-1, 0, 3, 5, 9, 12}, 9));
        System.out.println("Index of 2 (Expected: -1): " + solver.search(new int[]{-1, 0, 3, 5, 9, 12}, 2));
    }
}
