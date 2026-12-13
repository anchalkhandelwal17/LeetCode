class Solution {
    public int longestGoodSubsequence(int[] nums) {

        int n = nums.length;
        int[][] dp = new int[n][n];
        for (int[] arr : dp) {
            Arrays.fill(arr, -1);
        }

        return lis(nums, 0, -1, dp);
    }

    public int lis(int[] nums, int i, int prev_idx, int[][] dp) {
        // base;
        if (i >= nums.length) {
            return 0;
        }
        if (prev_idx != -1 && dp[i][prev_idx] != -1) {
            return dp[i][prev_idx];
        }

        int pick = 0;
        if (prev_idx == -1 || isPrime(Math.abs(nums[prev_idx] - nums[i]))) {
            pick = 1 + lis(nums, i + 1, i, dp);
        }

        int not_pick = 0 + lis(nums, i + 1, prev_idx, dp);

        if (prev_idx != -1) {
            dp[i][prev_idx] = Math.max(pick, not_pick);
        }

        return Math.max(pick, not_pick);
    }

    public boolean isPrime(int n) {

        // Check if n is 1 or 0
        if (n <= 1)
            return false;

        // Check if n is 2 or 3
        if (n == 2 || n == 3)
            return true;

        // Check whether n is divisible by 2 or 3
        if (n % 2 == 0 || n % 3 == 0)
            return false;

        //Check numbers of the form 6k ± 1 up to √n
        for (int i = 5; i * i <= n; i = i + 6)
            if (n % i == 0 || n % (i + 2) == 0)
                return false;

        return true;
    }
}