class Solution {
    private int solve(int i, int dp[], int[] nums,int end) {
        if(i > end ) return 0;
        if (dp[i] != -1)
            return dp[i];

        int case1 = nums[i] + solve(i + 2, dp, nums,end);
        int case2 = solve(i + 1,dp, nums,end);
        return dp[i] = Math.max(case1, case2);
    }

    public int rob(int[] nums) {
        if(nums.length==1) return nums[0];
        int[] dp1 = new int[nums.length];
        int[] dp2=new int[nums.length];
        Arrays.fill(dp1, -1);
        Arrays.fill(dp2,-1);
         

        int case1=solve(0,dp1,nums,nums.length-2);
        int case2=solve(1,dp2,nums,nums.length-1);

        return Math.max(case1,case2);
    }
}
