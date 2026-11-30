
class Solution {
    public int maxRotateFunction(int[] nums) {
        int n = nums.length;

        long sum = 0;
        long x = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
            x += (long) i * nums[i];
        }

        long ans = x;

        for (int i = n - 1; i > 0; i--) {
            x = x + sum - (long) n * nums[i];
            ans = Math.max(ans, x);
        }

        return (int) ans;
    }
}
