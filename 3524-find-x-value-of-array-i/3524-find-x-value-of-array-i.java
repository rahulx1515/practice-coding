class Solution {
    public long[] resultArray(int[] nums, int k) {
        long[] res = new long[k];
        long[] dp = new long[k];

        for (int num : nums) {
            int val = num % k;
            long[] nextDp = new long[k];
            nextDp[val]++;

            for (int r = 0; r < k; r++) {
                if (dp[r] > 0) {
                    nextDp[(r * val) % k] += dp[r];
                }
            }

            dp = nextDp;
            for (int r = 0; r < k; r++) {
                res[r] += dp[r];
            }
        }

        return res;
    }
}