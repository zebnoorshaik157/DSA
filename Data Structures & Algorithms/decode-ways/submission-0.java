class Solution {
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n + 1];
        dp[n] = 1;

        for (int i = n - 1; i >= 0; i--) {
            if (s.charAt(i) == '0') {
                dp[i] = 0;
                continue;
            }

            int take1 = dp[i + 1];
            int take2 = 0;

            if ((i + 1) < n
                && (s.charAt(i) == '1' || s.charAt(i) == '2' && s.charAt(i + 1) <= '6')) {
                take2 = dp[i + 2];
            }
            dp[i] = take1 + take2;
        }
        return dp[0];
    }
}
