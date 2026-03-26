 //LeetCode Solutions
// - Solved: 1 problem
// - Language: Java
// - Goal: Crack Amazon
// ## Problems
// - Best Time to Buy and Sell Stock 
// TC - O(n)
package ARRAYS;
public class BestTimeToBuySellStock {
    public int maxProfit(int[] prices) {
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int i = 0; i < prices.length; i++) {
            if (prices[i] < buyPrice) {
                buyPrice = prices[i];   // buy at lowest price
            } else {
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(maxProfit, profit); // update max profit
            }
        }

        return maxProfit;
    }
}
