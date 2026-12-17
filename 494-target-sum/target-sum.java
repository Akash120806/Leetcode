class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum =0 ;
       // if(nums.length==1 && nums[0]==target)return 1;
       // if(nums.length==2 && nums[0]+nums[1]==target || Math.abs( nums[0]-nums[1])==target)return 2;
        for(int i :nums)sum+=i;
        sum=Math.abs(sum);
        if(Math.abs(target)>Math.abs(sum)) return 0; 
        if((sum - target) % 2 != 0) return 0; 
      //  if((sum-target)%2!=0)return 0;
        int tar= (sum-target)/2;
        int[][]dp = new int[nums.length+1][tar+1];
        // for(int i =0 ; i<=nums.length ;i++){
        //     dp[i][0]=1;
        // }
        dp[0][0]=1;
        for(int i =1; i<=nums.length ; i++ ){
            for(int j =0 ; j<=tar ; j++){
                dp[i][j]=dp[i-1][j];
                if(j-nums[i-1]>=0){
                    dp[i][j]=dp[i][j]+dp[i-1][ j-nums[i-1]];
                }
            }
        }
        return dp[nums.length][tar];

        

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna