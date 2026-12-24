class Solution {
    public int maxProfit(int[] prices) {
        int ans = 0;
        int min = prices[0];
        int n = prices.length;
        for(int i = 0; i < n; i++){
            int temp = prices[i] - min;
            ans = Math.max(ans, temp);
            min = Math.min(min,prices[i]);
        }
        return ans;
    }
}