import java.util.Arrays;

public class Rob {
    public int rob(int[] nums) {
        int cache[] = new int[nums.length];
        Arrays.fill(cache, -1);
        return solve(nums, nums.length - 1, cache);
    }

    public int solve(int nums[], int i, int cache[]) {
        if (i < 0)
            return 0;
        if (i == 0)
            return nums[0];

        if(cache[i]!=-1){
            return cache[i];
        }

        int robCurrent = nums[i] + solve(nums, i-2, cache);
        int skipCurrent = 0 + solve(nums, i-1, cache);

        return cache[i] = Math.max(skipCurrent, robCurrent);
    }

    public static void main(String[] args) {
        int arr[] = { 10, 1000, 10 };
        Rob rob = new Rob();
        System.out.println(rob.rob(arr));
    }
}