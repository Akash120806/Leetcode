class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount==0)return 0;
        Arrays.sort(coins);
        //if(coins.length==1 &&  amount%coins[0]==0)return amount/coins[0];
        if(amount%coins[coins.length-1]==0)return amount/coins[coins.length-1];
        int[][] dp = new int[coins.length +1][amount+1];
        Arrays.sort(coins);
        for(int[] row:dp){
             Arrays.fill(row,Integer.MAX_VALUE);
         } 
        for(int i =0 ;i<=coins.length;i++){
              dp[i][0]=0;
           
        }     
        for(int i = 1; i<=coins.length ; i++){
            for(int j = 1 ; j<=amount ; j++){
                dp[i][j]=dp[i-1][j];
                if(j-coins[i-1]>0 && dp[i][j-coins[i-1]]<Integer.MAX_VALUE){
                   
                    dp[i][j]=Math.min(dp[i][j-coins[i-1]]+1,dp[i][j]);
                }
                else if(j-coins[i-1]==0) dp[i][j]=1;
            }
        }
        if(dp[coins.length][amount]<Integer.MAX_VALUE)return dp[coins.length][amount];
        return -1;

    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna