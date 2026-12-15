// Time Complexity: O(n)
// Space Complexity: O(n)
class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();

        for (int i = 0; i < n; i++) {
            if (Character.isDigit(arr[i])) {
                arr[i] = (char) (arr[i-1] + (arr[i] - '0'));
            }
        }

        return new String(arr);
    }
}
