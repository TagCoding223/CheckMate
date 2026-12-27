import java.util.Arrays;

public class TopDown {
    public int climbStairs(int n){
        if (n < 0) return 0;
        int cache[] = new int[n+1];
        Arrays.fill(cache, -1);
        return solve(n, cache);
    }

    private int solve(int i, int cache[]){
        if(i<0) return 0;
        if(i==0) return 1;

        if(cache[i]!=-1){
            return cache[i];
        }

        cache[i] = solve(i-1, cache) + solve(i-2, cache);
        return cache[i];
    }

    public static void main(String[] args) {
        int n = 2;
        System.out.println("There are "+new TopDown().climbStairs(n)+" ways to climb to the top.");
    }
}
