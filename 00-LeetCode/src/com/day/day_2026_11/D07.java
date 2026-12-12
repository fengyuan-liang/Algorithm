package com.day.day_2026_11;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

/**
 *
 *
 * @author Eureka <liangfengyuan1024@gmail.com>
 * @since 2026/11/22 21:44
 */
public class D07 {

    @Test
    public void test() {
        System.out.println(minCost(new int[]{2, -7, 3, -5}));
    }

    public long minCost(int[] nums) {
        long f0 = 0;
        long f1 = Long.MAX_VALUE / 2;  // 首元素已选，dp[0] 不能选
        for (int i = 1; i < nums.length - 1; i++) {
            long nf0 = Math.min(f0, f1 + nums[i]);
            long nf1 = Math.min(f1, f0 + nums[i]);
            f0 = nf0;
            f1 = nf1;
        }
        return f0 + nums[0] + nums[nums.length - 1];
    }

    @Test
    public void test02() {
        System.out.println(cuttingBamboo(10));
        System.out.println(cuttingBamboo(2));
    }

    public int cuttingBamboo(int bamboo_len) {
        int n = bamboo_len;
        long[] dp = new long[n + 1];
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                dp[i] = Math.max(dp[i], j * Math.max(i - j, dp[i - j]));
            }
        }
        return (int) dp[n] % 1000000007;
    }

    @Test
    public void test03() {
        System.out.println(maxProduct(new int[]{2, 3, -2, 4}));
        System.out.println(maxProduct(new int[]{-2, 0, -1}));
        System.out.println(maxProduct(new int[]{-2}));
    }

    // dp[1] = nums[0]
    // dp[2] = max(dp[1], nums[1], dp[0] * nums[1])
    // dp[3] = max(dp[2], nums[2], dp[2] * nums[2])
    // max_dp[n] = max(nums[n-1], max_dp[n-1] * nums[n-1], min_dp[n-1]] * nums[n-1]])
    //
    public int maxProduct(int[] nums) {
        int[] maxDp = new int[nums.length + 1];
        int[] minDp = new int[nums.length + 1];
        maxDp[0] = nums[0];
        minDp[0] = nums[0];
        int ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int x = nums[i];
            maxDp[i] = Math.max(x, Math.max(maxDp[i - 1] * x, minDp[i - 1] * x));
            minDp[i] = Math.min(x, Math.min(maxDp[i - 1] * x, minDp[i - 1] * x));
            ans = Math.max(ans, maxDp[i]);
        }
        return ans;
    }

    @Test
    public void test04() {
        System.out.println(Arrays.toString(sortArray(new int[]{2, 3, -2, 4})));
        System.out.println(Arrays.toString(sortArray(new int[]{-2, 0, -1})));
        System.out.println(Arrays.toString(sortArray(new int[]{-2})));
    }

    public int[] sortArray(int[] nums) {
        return quickSort(nums, 0, nums.length - 1);
    }

    int[] quickSort(int[] nums, int left, int right) {
        // 只有0或1个元素 不用排序
        if (left >= right) {
            return nums;
        }
        int pivot = nums[left], i = left, j = right;
        while (i < j) {
            while (i < j && nums[j] >= pivot) {
                j--;
            }
            nums[i] = nums[j];
            while (i < j && nums[i] <= pivot) {
                i++;
            }
            nums[j] = nums[i];
        }
        nums[i] = pivot;
        quickSort(nums, left, i - 1);
        quickSort(nums, i + 1, right);
        return nums;
    }

    @Test
    public void test05() {
        System.out.println(climbStairs(3));
    }

    // dp[n] = dp[n-1] + dp[n-2]
    public int climbStairs(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return climbStairs(n, memo);
    }

    public int climbStairs(int n, int[] memo) {
        if (n < 3) {
            return n;
        }
        if (memo[n] != -1) {
            return memo[n];
        }
        int ans = climbStairs(n - 1, memo) + climbStairs(n - 2, memo);
        memo[n] = ans;
        return ans;
    }

    @Test
    public void test06() {
        System.out.println(maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));
    }

    // 前缀和解法
    // arr[0] + arr[1] + ... + arr[n] = pre[n+1]
    // arr[left, right] = arr[0, right] - arr[0, left-1] = pre[right+1] - pre[left]
    // -2, 1, -3, 4, -1, 2, 1, -5, 4
    //     -1 -4  0
    public int maxSubArray(int[] nums) {
        int[] dp = new int[nums.length + 1];
        dp[0] = nums[0];
        int ans = dp[0];
        for (int i = 1; i < nums.length; i++) {
            dp[i] = Math.max(dp[i - 1], 0) + nums[i];
            ans = Math.max(ans, dp[i]);
        }
        return ans;
    }

    public int maxProfit(int[] prices) {
        int ans = 0;
        int minIndex = 0;
        for (int i = 1; i < prices.length; i++) {
            if (prices[i] < prices[minIndex]) {
                // 可能是更适合的买点
                minIndex = i;
            } else {
                // 可能是合适的卖点
                ans = Math.max(ans, prices[i] - prices[minIndex]);
            }
        }
        return ans;
    }

    @Test
    public void test07() {
        System.out.println(Arrays.toString(productExceptSelf(new int[]{1, 2, 3, 4})));
    }

    // 1, 2, 3, 4
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] pre = new int[n];
        pre[0] = 1;
        for (int i = 1; i < n; i++) {
            pre[i] = pre[i - 1] * nums[i - 1];
        }
        int[] suf = new int[n];
        suf[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suf[i] = suf[i + 1] * nums[i + 1];
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = pre[i] * suf[i];
        }
        return ans;
    }
}
