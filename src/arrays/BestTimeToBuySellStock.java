package arrays;

public class BestTimeToBuySellStock {

    public static int maxProfit(int[] prices) {
        int minPrice = Integer.MAX_VALUE;
        int bestProfit = 0;

        for (int price : prices) {
            if (price < minPrice) {
                minPrice = price;
            }
            int profit = price - minPrice;
            if (profit > bestProfit) {
                bestProfit = profit;
            }
        }
        return bestProfit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[]{7, 1, 5, 3, 6, 4}));   // 5
        System.out.println(maxProfit(new int[]{7, 6, 4, 3, 1}));      // 0
        System.out.println(maxProfit(new int[]{5}));                  // 0
    }
}
