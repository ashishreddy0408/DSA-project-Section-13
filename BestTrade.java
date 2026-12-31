/** Milestone 3 (Week 5): best single buy/sell using a running minimum, O(n). */
public class BestTrade {

    static String findBest(int[] closes) {
        int minDay = 0, buy = 0, sell = 0, profit = 0;
        for (int day = 1; day < closes.length; day++) {
            if (closes[day] - closes[minDay] > profit) {
                profit = closes[day] - closes[minDay];
                buy = minDay;
                sell = day;
            }
            if (closes[day] < closes[minDay]) minDay = day;
        }
        if (profit == 0) return "profit=0 (no trade)";
        return "profit=" + profit + " (buy day " + buy + ", sell day " + sell + ")";
    }
}
