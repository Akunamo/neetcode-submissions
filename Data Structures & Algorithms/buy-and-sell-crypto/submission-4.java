class Solution {
    public int maxProfit(int[] prices) {
        int profit = 0;
        int left = 0;
        int right = left + 1;

        while(left < right && right < prices.length)
        {
            int diff = prices[right] - prices[left];
            profit = Math.max(profit,diff);
            if(diff < 0)
            {
                left = right;
                right++;
            } else {
                right++;
            }
        }
        return profit;
    }
}
