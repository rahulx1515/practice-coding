class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] preNums = new long[n + 1];
        long[] preCost = new long[n + 1];

        for (int i = 0; i < n; i++) {
            preNums[i + 1] = preNums[i] + nums[i];
            preCost[i + 1] = preCost[i] + cost[i];
        }

        long[] dp = new long[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            long minCost = Long.MAX_VALUE;
            long suffixCost = preCost[n] - preCost[i];
            long kShift = k * suffixCost;

            for (int j = i; j < n; j++) {
                long subCost = preNums[j + 1] * (preCost[j + 1] - preCost[i]) + kShift + dp[j + 1];
                if (subCost < minCost) {
                    minCost = subCost;
                }
            }
            dp[i] = minCost;
        }

        return dp[0];
    }
}