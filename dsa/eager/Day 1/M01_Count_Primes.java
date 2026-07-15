import java.util.Scanner;
import java.util.Arrays;

public class M01_Count_Primes {
    public int countPrimes(int n) {
        // Edge cases: 0, 1, and 2 have zero prime numbers strictly less than them.
        if (n <= 2) {
            return 0;
        }

        boolean[] isPrime = new boolean[n];
        Arrays.fill(isPrime, true);
        
        // 0 and 1 are not prime by definition
        isPrime[0] = false;
        isPrime[1] = false;

        // Outer loop runs up to square root of n
        for (int i = 2; i * i < n; i++) {
            if (isPrime[i]) {
                // Inner loop starts at i^2, and we use addition (j += i) instead of multiplication
                for (int j = i * i; j < n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        // Final pass to count the primes
        int count = 0;
        for (int i = 2; i < n; i++) {
            if (isPrime[i]) {
                count++;
            }
        }

        return count;
    }

    public static void main(String [] args){
        System.out.println(new M01_Count_Primes().countPrimes(10));
    }
}
