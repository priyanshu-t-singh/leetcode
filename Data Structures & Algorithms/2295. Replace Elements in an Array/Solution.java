// Time Complexity: O(n + m)
// Space Complexity: O(n)
//    where n is the length of nums and m is the length of operations
class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> mp = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            mp.put(nums[i], i);
        }

        for (int i = 0; i < operations.length; i++) {
            int first = mp.get(operations[i][0]);
            int second = operations[i][1];
            nums[first] = second;
            mp.put(second, first);
        }

        return nums;
    }
}
