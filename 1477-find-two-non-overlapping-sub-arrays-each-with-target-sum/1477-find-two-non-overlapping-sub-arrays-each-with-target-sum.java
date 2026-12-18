class Solution {
    public int minSumOfLengths(int[] arr, int target) {
        int n = arr.length;
        int INF = n + 1;
        int[] dp = new int[n];
        int left = 0;
        int sum = 0;
        int best = INF;
        int ans = INF;

        for (int right = 0; right < n; right++) {
            sum += arr[right];
            while (sum > target) {
                sum -= arr[left++];
            }
            if (sum == target) {
                int len = right - left + 1;
                if (left > 0 && dp[left - 1] != INF) {
                    ans = Math.min(ans, dp[left - 1] + len);
                }
                best = Math.min(best, len);
            }
            dp[right] = best;
        }

        return ans == INF ? -1 : ans;
    }
}