
class Solution {
    public int maxProfit(int[] prices, int fee) {

        int b = -prices[0];
        int s = 0;

        for (int i = 1; i < prices.length; i++) {

            int Buy = b;
            int Sell = s;

            b = Math.max(Buy, Sell - prices[i]);

            s= Math.max(Sell, Buy + prices[i] - fee);
        }

        return s;
    }
}


// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna