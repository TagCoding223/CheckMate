public class ZeroOneKnapsack_TD {

    public int knapsack(int[] value, int[] weight, int W) {
        // No need to pass an initial profit of 0.
        int cache[][] = new int[value.length + 1][W + 1];
        return solve(value, weight, W, value.length - 1, cache);
    }

    public int solve(int[] value, int[] weight, int W, int i, int cache[][]) {
        // Base case: If no items left, or no weight capacity left, profit is 0
        if (i < 0 || W == 0)
            return 0;

        int takeCurrent = 0;
        int skipCurrent = 0;

        if (cache[i + 1][W] != 0) {
            return cache[i + 1][W];
        }

        // Choice 1: Take (only if it fits)
        if (weight[i] <= W) {
            // Parent adds value[i] to whatever the child returns
            takeCurrent = value[i] + solve(value, weight, W - weight[i], i - 1, cache);
        }

        // Choice 2: Skip
        skipCurrent = 0 + solve(value, weight, W, i - 1, cache);

        return cache[i + 1][W] = Math.max(takeCurrent, skipCurrent);
    }

    public static void main(String[] args) {
        ZeroOneKnapsack_TD obj = new ZeroOneKnapsack_TD();
        int value[] = { 1, 2, 3 };
        int weight[] = { 4, 5, 1 };
        int W = 4;
        System.out.println(obj.knapsack(value, weight, W));
    }

}
