class Solution {
    public boolean canPartition(int[] nums) {
        if(nums.length==1)return false;
        if(nums.length==2)return nums[0]==nums[1];
        int mid= 0;
        int sum=0;
        for(int i : nums){
            sum+=i;
        }
        if(sum%2!=0)return false;
        mid=sum/2;
        boolean dp[][] = new boolean[nums.length+1][mid+1];
        for(boolean []row :dp){
            Arrays.fill(row,false);
        }
         for (int i = 0; i <= nums.length; i++) {
            dp[i][0] = true;
        }


        for(int i =1;i<=nums.length;i++){
            for(int j =1; j<=mid; j++){
                dp[i][j]=dp[i-1][j];
                if (nums[i - 1] <= j) {
                    dp[i][j] = dp[i][j] ||
                    dp[i - 1][j - nums[i - 1]];
            }
        }
      
    }
      return dp[nums.length][mid];
    }
 }

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna