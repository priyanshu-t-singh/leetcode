// Time Complexity: O(n)
// Space Complexity: O(1)
//      where n is the length of the string s
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int k = 0;

        for (int i = 0; i < words.length && n - k > 0; i++) {
            int l = words[i].length();
            if (l > n - k) {
                return false;
            }

            for (int j = 0; j < l; j++) {
                if (s.charAt(k++) != words[i].charAt(j)) {
                    return false;
                }
            }
        }

        return k == n;
    }
}
