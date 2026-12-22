// Time Complexity: O(n log n)
// Space Complexity: O(n)
class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> mp = new HashMap<>();
        for (char ch : s.toCharArray()) {
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }

        List<Integer> arr = new ArrayList<>(mp.values());
        Collections.sort(arr);
        
        int n = Math.max(arr.size() - k, 0);
        int result = 0;
        for (int i = 0; i < n; i++) {
            result += arr.get(i);
        }

        return result;
    }
}
