class Solution {
    int start = 0;
    int maxlen = 0;
    private void solve(String s, int left, int right) {
        if (left < 0 || right >= s.length())
            return;

        if (s.charAt(left) != s.charAt(right))
            return;

        int currentWindowLength = (right - left + 1);
        if (currentWindowLength > maxlen) {
            start=left;
            maxlen = currentWindowLength;
        }
        solve(s, left - 1, right + 1);
    }
    public String longestPalindrome(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            solve(s, i, i);
            solve(s, i, i + 1);
        }
        return s.substring(start, start + maxlen);
    }
}
