import java.util.Arrays;

class Solution {

    int minCost(int[] height) {

        int n = height.length;

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        return jump(n - 1, height, dp);
    }

    int jump(int i, int height[], int dp[]) {

        if (i == 0) {
            return 0;
        }

        if (dp[i] != -1) {
            return dp[i];
        }

        int o_j = jump(i - 1, height, dp)
                + Math.abs(height[i] - height[i - 1]);

        int t_j = Integer.MAX_VALUE;

        if (i > 1) {
            t_j = jump(i - 2, height, dp)
                    + Math.abs(height[i] - height[i - 2]);
        }

        dp[i] = Math.min(o_j, t_j);

        return dp[i];
    }
}