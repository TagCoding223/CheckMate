public class RobotMove_TD {
    public int uniquePaths(int m, int n) {
        // Start the robot at the bottom-right corner
        int cache[][] = new int[m][n];
        return solve(m - 1, n - 1, cache);
    }

    private int solve(int r, int c, int [][]cache) {
        // 1. Base Cases
        if (r == 0 && c == 0)
            return 1;
        if (r < 0 || c < 0)
            return 0;

        if(cache[r][c]!=0){
            return cache[r][c];
        }

        // 2. Choices and Recursion
        return cache[r][c] = solve(r - 1, c, cache) + solve(r, c - 1, cache);
    }

    public static void main(String[] args) {
        RobotMove_TD obj = new RobotMove_TD();
        System.out.println(obj.uniquePaths(3, 3));
    }
}
