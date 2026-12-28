class Solution {

    int ans = Integer.MIN_VALUE;

    private void solve(int[] nums, int i, int maxprod, int minprod) {

        if (i == nums.length) return;

        int a = nums[i];
        int b = nums[i] * maxprod;
        int c = nums[i] * minprod;

        int newmax = Math.max(a, Math.max(b, c));
        int newmin = Math.min(a, Math.min(b, c));

        ans = Math.max(ans, newmax);

        solve(nums, i + 1, newmax, newmin);
    }

    public int maxProduct(int[] nums) {

        ans = Integer.MIN_VALUE;

        solve(nums, 0, 1, 1);

        return ans;
    }
}