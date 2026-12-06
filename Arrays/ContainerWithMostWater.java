package Arrays;

/**
 * LeetCode 11: Container With Most Water
 * URL: https://leetcode.com/problems/container-with-most-water/
 * Difficulty: Medium
 *
 * Approach: Two Pointers converging from both ends
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class ContainerWithMostWater {

    public int maxArea(int[] height) {
        int left = 0;
        int right = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int width = right - left;
            int minHeight = Math.min(height[left], height[right]);
            maxWater = Math.max(maxWater, width * minHeight);

            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {
        ContainerWithMostWater solver = new ContainerWithMostWater();
        System.out.println("Max Area (Expected: 49): " + solver.maxArea(new int[]{1, 8, 6, 2, 5, 4, 8, 3, 7}));
        System.out.println("Max Area (Expected: 1): " + solver.maxArea(new int[]{1, 1}));
    }
}
