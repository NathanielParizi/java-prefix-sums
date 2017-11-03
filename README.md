# Prefix sums in Java

A prefix sum records the total before an index. For the array `[2, -1, 2, 1]`, the prefix sums are `[0, 2, 1, 3, 4]`. The leading zero makes ranges starting at index zero work with the same formula as every other range.

**Range sum.** For a range starting at `start` and ending just before `end`, subtract `prefix[start]` from `prefix[end]`. The sum from index 1 through index 3 is `4 - 2 = 2`. Building the array takes O(n) time and space. Each subsequent query takes O(1) time.

**Count subarrays with a target sum.** If the running sum is `s`, every earlier prefix equal to `s - target` starts a matching subarray. Count those prefixes before recording the current one so only nonempty subarrays count. This works with negative numbers and repeated prefix sums. For target `3`, both `[2, -1, 2]` and the final `[2, 1]` qualify. Expected time is O(n), with O(n) extra space.

## Run

```sh
javac PrefixSums.java
java PrefixSums
```

The range sum and the subarray count each print `2`.
