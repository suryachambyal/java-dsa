package J01_Arrays;

public class A22_StockBuyAndSell {

    public static void main(String[] args) {

        int[] prices = {7, 1, 5, 3, 6, 4};

        int profit = maxProfit(prices);

        System.out.println("Maximum Profit: " + profit);
    }

    public static int maxProfit(int[] prices) {

        int minPrice = prices[0];
        int maxProfit = 0;

        for (int i = 1; i < prices.length; i++) {

            // Update the minimum price seen so far
            minPrice = Math.min(minPrice, prices[i]);

            // Calculate profit if sold today
            maxProfit = Math.max(maxProfit, prices[i] - minPrice);
        }

        return maxProfit;
    }
}