public class M01_Power_Function{
    long powerFunction(int x, int n, int M){
        // Base case: anything to the power of 0 is 1
        if (n == 0) {
            return 1;
        }

        // Step 1: Calculate the power for n / 2 ONCE and store it
        long half = powerFunction(x, n / 2, M);

        // Step 2: Square the half result. 
        // We use modulo here to ensure the square doesn't overflow.
        long result = (half * half) % M;

        // Step 3: If n is odd, we must multiply by x one more time
        if (n % 2 != 0) {
            // Modulo applied again to prevent overflow on this final multiplication
            result = (result * (x % M)) % M;
        }

        return result;
    }
    public static void main(String [] args){
        int x = 2;
        int n = 10;
        int M = 1000000007;

        System.out.println(new M01_Power_Function().powerFunction(x,n,M));

    }
}