import java.util.Arrays;

public class ZeroOneKnapsack_BU_with_Item {
    public int knapsack(int value[], int weight[], int W){
        int dp[][] = new int[value.length+1][W+1];

        for(int row[]: dp){
            Arrays.fill(row, -1);
        }

        for (int i = 0; i < value.length+1; i++) {
            for (int j = 0; j < W+1; j++) {
                if(i == 0 || j == 0){
                    dp[i][j] = 0;
                }else{
                    if(weight[i-1]<=j){
                        dp[i][j] = value[i-1] + dp[i-1][j-weight[i-1]];
                    }else{
                        dp[i][j] = dp[i-1][j];
                    }
                }
            }
        }

        items(dp,W,value.length,weight);

        return dp[value.length][W];

    }
    public void items(int dp[][], int W, int i, int []weight){
        if(W<=0 || i<=0) return;
        if(dp[i][W]!=dp[i-1][W]){
            items(dp, W-weight[i-1], i-1, weight);
            System.out.println("Item "+i+" taken.");
        }else{
            items(dp, W, i-1, weight);
        }
    }
    public static void main(String[] args) {
        ZeroOneKnapsack_BU_with_Item obj = new ZeroOneKnapsack_BU_with_Item();
        int value[] = { 1, 2, 3 };
        int weight[] = { 4, 5, 1 };
        int W = 4;
        System.out.println("Maximum profit: "+obj.knapsack(value, weight, W));
        System.out.println("Maximum profit: "+obj.knapsack(new int[]{10, 40, 30, 50}, new int[]{5, 4, 2, 3}, 5));
    }
}
