import java.util.Arrays;

/** Milestone 2 (Week 4): subset sum with memoisation, O(n * budget). */
public class BudgetPlanner {

    static int maxSpend(int[] prices, int budget) {
        int[][] memo = new int[prices.length][budget + 1];
        for (int[] row : memo) Arrays.fill(row, -1);
        return solve(prices, 0, budget, memo);
    }

    // Largest total <= left using shares from index i onwards
    private static int solve(int[] prices, int i, int left, int[][] memo) {
        if (i == prices.length) return 0;
        if (memo[i][left] != -1) return memo[i][left];
        int best = solve(prices, i + 1, left, memo);              // skip
        if (prices[i] <= left) {                                  // take
            best = Math.max(best, prices[i] + solve(prices, i + 1, left - prices[i], memo));
        }
        memo[i][left] = best;
        return best;
    }
}
