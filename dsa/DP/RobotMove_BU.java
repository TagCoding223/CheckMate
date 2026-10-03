public class RobotMove_BU {
    public int uniquePaths(int m, int n) {
        int[][] dp = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                // Base condition: first row or first column has only 1 path
                if (i == 0 || j == 0) {
                    dp[i][j] = 1;
                } else {
                    // Recurrence relation you proved on paper
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
        }

        return dp[m - 1][n - 1];
    }

    public static void main(String[] args) {
        RobotMove_BU obj = new RobotMove_BU();
        System.out.println(obj.uniquePaths(3, 3));
    }
}
