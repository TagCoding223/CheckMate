public class RobotMove_BF {
    public int uniquePaths(int m, int n) {
        // Start the robot at the bottom-right corner
        return solve(m - 1, n - 1);
    }

    private int solve(int r, int c) {
        // 1. Base Cases
        if (r == 0 && c == 0)
            return 1;
        if (r < 0 || c < 0)
            return 0;

        // 2. Choices and Recursion
        return solve(r - 1, c) + solve(r, c - 1);
    }

    public static void main(String[] args) {
        RobotMove_BF obj = new RobotMove_BF();
        System.out.println(obj.uniquePaths(3, 3));
    }
}
