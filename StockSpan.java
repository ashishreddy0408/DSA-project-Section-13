/** Milestone 6 (Week 12): stock span with a monotonic stack, O(n). */
public class StockSpan {

    static int[] spans(int[] prices) {
        int[] span = new int[prices.length];
        int[] stack = new int[prices.length];   // indexes of higher prices
        int top = -1;
        for (int i = 0; i < prices.length; i++) {
            while (top >= 0 && prices[stack[top]] <= prices[i]) top--;
            span[i] = (top < 0) ? i + 1 : i - stack[top];
            stack[++top] = i;
        }
        return span;
    }
}
