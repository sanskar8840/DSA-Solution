class Solution {
    public int maxProfit(int[] prices) {
        int max=0;
        int min=prices[0];
        for(int i=1;i<prices.length;i++){
            int curr=prices[i];
            max=Math.max(curr-min,max);
            min=Math.min(min,curr);

        }
        return max;

        
    }
}