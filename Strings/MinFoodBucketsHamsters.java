package Strings;

/**
 * LeetCode 2086: Minimum Number of Food Buckets to Feed the Hamsters
 * URL: https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
 * Difficulty: Medium
 *
 * Approach: Greedy left-to-right placement (prefer placing bucket on right to cover next hamster)
 * Time Complexity: O(n)
 * Space Complexity: O(n) for char array
 */
public class MinFoodBucketsHamsters {

    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int n = arr.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] == 'H') {
                // Already fed by a bucket on the left
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                // Greedily place bucket on the right if empty space exists
                if (i + 1 < n && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    buckets++;
                } else if (i > 0 && arr[i - 1] == '.') {
                    // Otherwise place on the left
                    arr[i - 1] = 'B';
                    buckets++;
                } else {
                    return -1;
                }
            }
        }

        return buckets;
    }

    public static void main(String[] args) {
        MinFoodBucketsHamsters solver = new MinFoodBucketsHamsters();
        System.out.println("Buckets (Expected: 2): " + solver.minimumBuckets("H..H"));
        System.out.println("Buckets (Expected: 1): " + solver.minimumBuckets(".H.H."));
        System.out.println("Buckets (Expected: -1): " + solver.minimumBuckets(".HHH."));
    }
}
