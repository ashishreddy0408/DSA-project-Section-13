import java.util.Arrays;

/** Entry point: runs every TickerTrail module on the sample data. */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== TickerTrail: Stock Watchlist Analytics ===");

        System.out.println("\n1. Duplicate trade confirmations");
        System.out.println(DuplicateTrades.analyse(StockData.ORDER_IDS));
        int n = StockData.ORDER_IDS.length;
        System.out.println("Comparison: brute force O(n^2) = "
                + DuplicateTrades.bruteForceComparisons(StockData.ORDER_IDS)
                + " comparisons, count array = " + n + " lookups (plus O(range) memory)");

        System.out.println("\n2. Spend a budget");
        System.out.println(BudgetPlanner.maxSpend(StockData.PRICES, StockData.BUDGET));

        System.out.println("\n3. Best single trade");
        System.out.println(BestTrade.findBest(StockData.CLOSES));

        System.out.println("\n4. Merge two exchanges");
        System.out.println(Arrays.toString(
                MergeExchanges.merge(StockData.NSE_TICKS, StockData.BSE_TICKS)));

        System.out.println("\n5. Price on a date");
        System.out.println(PriceLookup.lowerBound(StockData.TRADING_DAYS, StockData.SEARCH_DAY));

        System.out.println("\n6. Stock span");
        System.out.println(Arrays.toString(StockSpan.spans(StockData.SPAN_CLOSES)));
    }
}
