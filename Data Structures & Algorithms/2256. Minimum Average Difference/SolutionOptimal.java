// Time Complexity: O(n)
// Space Complexity: O(1)
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long totalSum = 0;
        for (int i = 0; i < n; i++) {
            totalSum += nums[i];
        }

        int idx = 0;
        long currSum = 0;
        long minElement = Long.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            currSum += nums[i];
            long diff = currSum / (i+1);
            if (i < n - 1) {
                diff = Math.abs(
                    diff - ((totalSum - currSum) / (n-i-1))
                );
            }

            if (diff < minElement) {
                minElement = diff;
                idx = i;
            }
        }

        return idx;
    }
}
