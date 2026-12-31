/** Milestone 5 (Week 8): lower bound binary search, O(log n). */
public class PriceLookup {

    // Index of the first day >= target (days.length if there is none)
    static int lowerBound(int[] days, int target) {
        int low = 0, high = days.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (days[mid] < target) low = mid + 1;
            else high = mid;
        }
        return low;
    }
}
