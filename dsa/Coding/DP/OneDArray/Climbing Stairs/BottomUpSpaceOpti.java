
public class BottomUpSpaceOpti {
    public int climbStairs(int n) {

        if (n < 0) return 0;
        if (n == 0) return 1;

        int prev2 = 1;
        int prev1 = 1;

        for (int i = 2; i <= n; i++) {

            int current = prev1 + prev2;

            prev2 = prev1;
            prev1 = current;
        }

        return prev1;
    }

    public static void main(String[] args) {

        int n = 5;

        System.out.println(
            new BottomUpSpaceOpti().climbStairs(n)
        );
    }

}
