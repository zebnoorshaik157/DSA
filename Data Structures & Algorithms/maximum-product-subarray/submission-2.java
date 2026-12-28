class Solution {
    public int maxProduct(int[] nums) {

        int maxprod = nums[0];
        int minprod = nums[0];
        int ans = nums[0];

        for (int i = 1; i < nums.length; i++) {

            int a = nums[i];
            int b = nums[i] * maxprod;
            int c = nums[i] * minprod;

            int newmax = Math.max(a, Math.max(b, c));
            int newmin = Math.min(a, Math.min(b, c));

            maxprod = newmax;
            minprod = newmin;

            ans = Math.max(ans, maxprod);
        }

        return ans;
    }
}