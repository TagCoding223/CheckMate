
public class BruteForce {
    public int climbStairs(int n){
        if(n<0) return 0;
        if(n==0) return 1;

        return climbStairs(n-1)+climbStairs(n-2);
    }
    
    public static void main(String[] args) {
        int n = 3;
        System.out.println("There are "+new BruteForce().climbStairs(n)+" ways to climb to the top.");
    }
}
