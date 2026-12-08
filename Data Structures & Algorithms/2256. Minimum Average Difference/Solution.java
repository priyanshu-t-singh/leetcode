// Time Complexity: O(n)
// Space Complexity: O(n)
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] prefixSum = new long[n+1];
        for (int i = 1; i <= n; i++) {
            prefixSum[i] = prefixSum[i-1] + nums[i-1];
        }

        int idx = 0;
        long minElement = Long.MAX_VALUE;
        for (int i = 1; i <= n; i++) {
            long diff = prefixSum[i] / i;
            if (i < n) {
                diff = Math.abs(
                    diff - (
                        (prefixSum[n] - prefixSum[i]) / (n-i)
                    )
                );
            }
            if (diff < minElement) {
                minElement = diff;
                idx = i-1;
            }
        }

        return idx;
    }
}
