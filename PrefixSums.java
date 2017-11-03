import java.util.HashMap;
import java.util.Map;

public class PrefixSums {
    static long[] buildPrefixSums(int[] values) {
        long[] prefix = new long[values.length + 1];
        for (int i = 0; i < values.length; i++) {
            prefix[i + 1] = prefix[i] + values[i];
        }
        return prefix;
    }

    static long rangeSum(long[] prefix, int start, int endExclusive) {
        if (start < 0 || start > endExclusive || endExclusive >= prefix.length) {
            throw new IndexOutOfBoundsException("Invalid half-open range");
        }
        return prefix[endExclusive] - prefix[start];
    }

    static long countSubarrays(int[] values, int target) {
        Map<Long, Long> frequencies = new HashMap<>();
        frequencies.put(0L, 1L); // Empty prefix, before the first element.
        long sum = 0;
        long count = 0;
        for (int value : values) {
            sum += value;
            count += frequencies.getOrDefault(sum - target, 0L);
            frequencies.merge(sum, 1L, Long::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        int[] values = {2, -1, 2, 1};
        System.out.println(rangeSum(buildPrefixSums(values), 1, 4));
        System.out.println(countSubarrays(values, 3));
    }
}
