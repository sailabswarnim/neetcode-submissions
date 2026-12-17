class Solution {
    // 2d DP table
    public int uniquePathsWithObstacles(int[][] obstacleGrid) {
        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;
        int[][] dp = new int[m+1][n+1];
        for(int i = 0; i <= m; i++){
            dp[i][n] = 0;
        }

        for(int j = 0; j <= n; j++){
            dp[m][j] = 0;
        }

        for(int i = m-1; i >= 0; i--){
            for(int j = n-1; j >= 0; j--){
                if(i == m-1 && j == n-1){
                    if(obstacleGrid[i][j] == 1){
                        dp[i][j] = 0;
                    } else {
                        dp[i][j] = 1;
                    }
                    continue;
                }

                if(obstacleGrid[i][j] == 1){
                    dp[i][j] = 0;
                    continue;
                }

                dp[i][j] = dp[i+1][j] + dp[i][j+1];
            }
        }

        return dp[0][0];
    }
}