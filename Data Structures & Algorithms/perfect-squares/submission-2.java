class Solution {
    // bottom up
    public int numSquares(int n) {
        int[] dp = new int[n+1];
        dp[0] = 0;

        for(int i = 1; i <= n; i++){
            int res = Integer.MAX_VALUE;
            for(int j = 1; (i - j * j) >= 0; j++){
                res = Math.min(res, 1 + dp[i - j * j]);
            }
            dp[i] = res;
        }

        return dp[n];
    }
}