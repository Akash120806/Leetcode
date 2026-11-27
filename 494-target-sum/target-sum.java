import java.util.*;

class Solution {

    int solve(int[] nums, int index, int target, int[][] dp, int sum) {

        if (Math.abs(target) > sum) return 0;

        if (index == nums.length) {
            return target == 0 ? 1 : 0;
        }

        if (dp[index][target + sum] != -1) {
            return dp[index][target + sum];
        }

        int plus = solve(nums, index + 1,
                         target - nums[index], dp, sum);

        int minus = solve(nums, index + 1,
                          target + nums[index], dp, sum);

        return dp[index][target + sum] = plus + minus;
    }

    public int findTargetSumWays(int[] nums, int target) {

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }

        if (Math.abs(target) > sum) return 0;

        int[][] dp = new int[nums.length][2 * sum + 1];

        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        return solve(nums, 0, target, dp, sum);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna