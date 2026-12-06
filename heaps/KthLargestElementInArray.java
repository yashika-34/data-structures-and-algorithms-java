package heaps;

import java.util.PriorityQueue;

/**
 * LeetCode 215: Kth Largest Element in an Array
 * URL: https://leetcode.com/problems/kth-largest-element-in-an-array/
 * Difficulty: Medium
 *
 * Approach: Min Heap of size k
 * Time Complexity: O(n log k)
 * Space Complexity: O(k)
 */
public class KthLargestElementInArray {

    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        return minHeap.peek();
    }

    public static void main(String[] args) {
        KthLargestElementInArray solver = new KthLargestElementInArray();
        System.out.println("2nd Largest (Expected: 5): " + solver.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
        System.out.println("4th Largest (Expected: 4): " + solver.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4));
    }
}
