class Solution {
    public int change(int amount, int[] coins) {
       if(amount==0)return 1 ;
       //if(coins.length==1 && coins[0]==amount)return 1; 
       int dp[][]=new int [coins.length+1][amount+1];
       Arrays.sort(coins);
       dp[0][0]=1;
       for(int i= 1; i<=coins.length ; i++){
        dp[i][0]=1;
       }
       for(int i = 1; i<=coins.length ; i++){
        for(int j = 1 ; j<=amount ; j++){

            dp[i][j]= dp[i-1][j];
            if(j-coins[i-1]>=0){
                dp[i][j]=dp[i][j]+dp[i][j-coins[i-1]];
            }
        }
       }
       return dp[coins.length][amount];


       
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna