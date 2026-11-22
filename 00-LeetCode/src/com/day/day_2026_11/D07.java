package com.day.day_2026_11;

import org.junit.jupiter.api.Test;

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
        int[] dp = new int[n + 1];
        dp[2] = 1;
        for (int i = 3; i <= n; i++) {
            for (int j = 1; j < i; j++) {
                dp[i] = Math.max(dp[i], j * Math.max(i - j, dp[i - j]));
            }
        }
        return dp[n];
    }
}
