class Solution {
    public int maxProfit(int[] prices) {
        int maxProf = 0, maxPrice = prices[prices.length - 1];

        for(int i = prices.length - 2; i >= 0; i--){
            if(prices[i] > maxPrice){
                maxPrice = prices[i];
            }else{
                maxProf = Math.max(maxProf, maxPrice - prices[i]);
            }
        }

        return maxProf;
    }
}
