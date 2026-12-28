class Solution {

    private Boolean[][] dp;

    private boolean solve(int i, int target, int[] nums) {

        if (target == 0)
            return true;

        if (i == nums.length)
            return false;

        if (dp[i][target] != null)
            return dp[i][target];

        // Take
        boolean take = false;

        if (nums[i] <= target) {
            take = solve(i + 1, target - nums[i], nums);
        }

        // Skip
        boolean skip = solve(i + 1, target, nums);

        return dp[i][target] = take || skip;
    }

    public boolean canPartition(int[] nums) {

        int sum = 0;

        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
        }

        if (sum % 2 != 0)
            return false;

        int target = sum / 2;

        dp = new Boolean[nums.length][target + 1];

        return solve(0, target, nums);
    }
}