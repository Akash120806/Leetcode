class Solution {
    public int findTargetSumWays(int[] nums, int target) {
         int sum = 0;
         int n=nums.length;

        for(int i = 0; i < n; i++) {
            sum += nums[i];
        }

        if(Math.abs(target) > sum) return 0;

        int s = sum;

        int[][] dp = new int[n + 1][2 * s + 1];

        dp[0][s] = 1;

        for(int i = 1; i <= n; i++) {

            for(int j = 0; j <= 2 * s; j++) {

                if(dp[i-1][j] != 0) {

                    if(j + nums[i-1] <= 2 * s) {
                        dp[i][j + nums[i-1]] =
                            (dp[i][j + nums[i-1]] + dp[i-1][j]);
                    }

                    if(j - nums[i-1] >= 0) {
                        dp[i][j - nums[i-1]] =
                            (dp[i][j - nums[i-1]] + dp[i-1][j]) ;
                    }
                }
            }
        }

        return dp[n][target + s];
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna