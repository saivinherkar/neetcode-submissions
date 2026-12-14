class Solution {
    public int maxProfit(int[] prices) {
        int res = 0;;
        int low= Integer.MAX_VALUE;

        for(int i=0; i<prices.length; i++){
             low = Math.min(low, prices[i]);
             res = Math.max(res, prices[i]-low);
        }
return res;
    }
}

