/** Milestone 1 (Week 1): duplicate trade confirmations using a count array. */
public class DuplicateTrades {

    // O(n + range) time, where range = maxId - minId + 1
    static String analyse(int[] ids) {
        if (ids.length == 0) return "repeats=0, distinct=0, first repeat=none";
        int min = ids[0], max = ids[0];
        for (int id : ids) {
            min = Math.min(min, id);
            max = Math.max(max, id);
        }
        int[] count = new int[max - min + 1];
        int repeats = 0, distinct = 0, first = -1;
        for (int id : ids) {
            if (count[id - min] == 0) {
                distinct++;
            } else {
                repeats++;
                if (first == -1) first = id;
            }
            count[id - min]++;
        }
        return "repeats=" + repeats + ", distinct=" + distinct
                + ", first repeat=" + (first == -1 ? "none" : String.valueOf(first));
    }

    // Brute force for comparison: count comparisons made, O(n^2)
    static int bruteForceComparisons(int[] ids) {
        int steps = 0;
        for (int i = 0; i < ids.length; i++) {
            for (int j = 0; j < i; j++) {
                steps++;
                if (ids[i] == ids[j]) break;
            }
        }
        return steps;
    }
}
