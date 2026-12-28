class Solution {
    private int solve(String s, int left, int right) {
        if (left < 0 || right >= s.length())
            return 0;

        if (s.charAt(left) != s.charAt(right))
            return 0;
        return 1+solve(s, left - 1, right + 1);
    }
    public int countSubstrings(String s) {
        int cnt = 0;
        for (int i = 0; i < s.length(); i++) {
            cnt += solve(s, i, i);
            cnt += solve(s, i, i + 1);
        }
        return cnt;
    }
}
