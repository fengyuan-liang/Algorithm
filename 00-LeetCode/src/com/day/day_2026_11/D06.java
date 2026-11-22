package com.day.day_2026_11;

import org.junit.jupiter.api.Test;

import java.util.*;

/**
 *
 *
 * @author Eureka <liangfengyuan1024@gmail.com>
 * @since 2026/11/15 19:00
 */
public class D06 {

    @Test
    public void test01() {
        int[] arr = {1, 2, 3, 4, 5, 6, 7};
        rotate(arr, 3);
        System.out.println(Arrays.toString(arr));
    }

    public void rotate(int[] nums, int k) {
        k %= nums.length;
        reverse(nums, 0, nums.length - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, nums.length - 1);
    }

    private void reverse(int[] nums, int left, int right) {
        while (left < right) {
            nums[left] ^= nums[right];
            nums[right] ^= nums[left];
            nums[left] ^= nums[right];
            left++;
            right--;
        }
    }


    @Test
    public void test02() {
        // 左左 左右 左右 右右 右左
        System.out.println(numTrees(3));
        System.out.println(numTrees(1));
    }


    public int numTrees(int n) {
        int[] dp = new int[n + 2];
        dp[0] = 1; // 乘法组合里用作单位元
        dp[1] = 1;
        for (int k = 2; k <= n; k++) {
            int total = 0;
            // 递归 dfs(i) * dfs(n-i+1)
            for (int i = 0; i < k; i++) {
                total += dp[i] * dp[k - i - 1];
            }
            dp[k] = total;
        }
        return dp[n];
    }

    @Test
    public void test03() {
        System.out.println(removeDuplicateLetters("bcabc"));
    }


    // cbacdcbc
    // cbadc

    public String removeDuplicateLetters(String s) {
        int[] count = new int[26];      // 剩余出现次数
        boolean[] inStack = new boolean[26]; // 是否已在栈中
        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }

        StringBuilder stack = new StringBuilder();
        for (char ch : s.toCharArray()) {
            count[ch - 'a']--;          // 当前字符用掉一次

            if (inStack[ch - 'a']) continue; // 已在栈中，跳过

            // 栈顶字符比当前大，且栈顶后面还会出现 → 弹出
            while (stack.length() > 0) {
                char top = stack.charAt(stack.length() - 1);
                if (top > ch && count[top - 'a'] > 0) {
                    stack.deleteCharAt(stack.length() - 1);
                    inStack[top - 'a'] = false;
                } else {
                    break;
                }
            }

            stack.append(ch);
            inStack[ch - 'a'] = true;
        }

        return stack.toString();
    }

    @Test
    public void test04() {
        System.out.println(coinChange(new int[]{1, 2, 5}, 5));
    }


    // `dp[i][c]`  = min(`dp[i][c - coins[i]]  + 1`, `dp[i-1][c] `)
    public int coinChange(int[] coins, int amount) {
        int[][] dp = new int[coins.length][amount + 1];
        int INF = Integer.MAX_VALUE;
        for (int[] arr : dp) {
            Arrays.fill(arr, INF);
        }
        // 金额为0
        for (int i = 0; i < coins.length; i++) {
            dp[i][0] = 0;
        }
        // 方程初始项 dp[0][c]
        for (int c = 1; c <= amount; c++) {
            if (c % coins[0] == 0) {
                dp[0][c] = c / coins[0];
            }
        }
        // 状态转移
        for (int i = 1; i < coins.length; i++) {
            for (int c = 1; c <= amount; c++) {
                // 不选
                dp[i][c] = dp[i - 1][c];
                // 选 要看是否能选
                if (coins[i] <= c && dp[i][c - coins[i]] != INF) {
                    dp[i][c] = Math.min(dp[i][c - coins[i]] + 1, dp[i - 1][c]);
                }
            }
        }
        return dp[coins.length - 1][amount] == INF ? -1 : dp[coins.length - 1][amount];
    }

    @Test
    public void test05() {
        System.out.println(change(5, new int[]{1, 2, 5}));
    }


    public int change(int amount, int[] coins) {
        int[][] memo = new int[coins.length][amount + 1];
        for (int[] row : memo) Arrays.fill(row, -1);   // -1 表示未计算
        return dfs(amount, coins.length - 1, coins, memo);
    }

    // 返回：用 coins[0..index] 凑出 amount 的方案数
    private int dfs(int amount, int index, int[] coins, int[][] memo) {
        if (amount == 0) {
            return 1;                       // 凑好了，算一种方案
        }
        if (index < 0) {
            return 0;                       // 没硬币了还没凑出，0 种
        }
        if (memo[index][amount] != -1) {
            return memo[index][amount];     // 缓存命中
        }

        int res = 0;
        // 不选 coins[index]
        res += dfs(amount, index - 1, coins, memo);
        // 选一枚 coins[index]，之后还能继续选 coins[index]（完全背包）
        if (coins[index] <= amount) {
            res += dfs(amount - coins[index], index, coins, memo);
        }

        memo[index][amount] = res;
        return res;
    }

    @Test
    public void test06() {
        {
            int[][] intervals = {
                    {1, 3},
                    {2, 6},
                    {8, 10},
                    {15, 18}
            };
            System.out.println(Arrays.deepToString(merge(intervals)));
        }
        {
            int[][] intervals = {
                    {1, 4},
                    {0, 4},
            };
            System.out.println(Arrays.deepToString(merge(intervals)));
        }
    }

    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, (a1, a2) -> a1[0] - a2[0]);
        int[][] ans = new int[intervals.length + 1][2];
        int[] current = intervals[0];
        int count = 0;
        for (int i = 1; i < intervals.length; i++) {
            // 可以和下一个区间合并
            if (intervals[i][0] <= current[1]) {
                current = new int[]{current[0], Math.max(current[1], intervals[i][1])};
            } else {
                // 合并不了了 记录答案
                ans[count++] = new int[]{current[0], current[1]};
                current = intervals[i];
            }
        }
        ans[count] = current;
        int[][] result = new int[count + 1][2];
        count = 0;
        for (int[] an : ans) {
            if (an[0] != 0 || an[1] != 0) {
                result[count++] = an;
            }
        }
        return result;
    }

    @Test
    public void test07() {
        // n = 6, edges = [[0,1],[0,2],[2,5],[3,4],[4,2]]
        int n = 6;
        List<List<Integer>> edges = new ArrayList<>();
        edges.add(Arrays.asList(0, 1));
        edges.add(Arrays.asList(0, 2));
        edges.add(Arrays.asList(2, 5));
        edges.add(Arrays.asList(3, 4));
        edges.add(Arrays.asList(4, 2));

        List<Integer> actual = findSmallestSetOfVertices(n, edges);
        System.out.println(actual);
    }

    public List<Integer> findSmallestSetOfVertices2(int n, List<List<Integer>> edges) {
        // 思路，遍历每个节点，比如0，往后找路径，如果路径长度为n-1，则符合要求
        // 0. 存储每个节点的路径长度
        Map<Integer, Integer> pathLengthMap = new HashMap<>();
        // 1. bfs遍历，用一个二维数组模拟
        int[] stack = new int[1000];
        for (List<Integer> edge : edges) {
            Integer from = edge.get(0);
            Integer to = edge.get(1);
            if (pathLengthMap.containsKey(from)) {
                // 看是否连续
                if (to - stack[from] == 1) {
                    pathLengthMap.merge(from, 1, Integer::sum);
                    stack[from]++;
                }
            } else {
                pathLengthMap.put(from, 0);
            }
        }
        List<Integer> ans = new ArrayList<>();
        for (Map.Entry<Integer, Integer> entry : pathLengthMap.entrySet()) {
            Integer from = entry.getKey();
            Integer path = entry.getValue();
            if (path == n - 1) {
                ans.add(from);
            }
        }
        return ans;
    }

    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        Set<Integer> fromSet = new HashSet<>();
        Set<Integer> toSet = new HashSet<>();
        for (List<Integer> edge : edges) {
            fromSet.add(edge.get(0));
            toSet.add(edge.get(1));
        }
        List<Integer> ans = new ArrayList<>();
        for (Integer from : fromSet) {
            if (!toSet.contains(from)) {
                ans.add(from);
            }
        }
        return ans;
    }

    @Test
    public void test08() {
        System.out.println(countDominantElements(new int[]{6, 4, 2}));
        System.out.println(countDominantElements(new int[]{96, 75, 55}));
    }


    public int countDominantElements(int[] nums) {
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            int offset = 0;
            if (i > 0) {
                sum += nums[i - 1];
                offset++;
            }
            if (i < nums.length - 1) {
                sum += nums[i + 1];
                offset++;
            }
            if (offset == 0) {
                offset = 1;
            }
            if (nums[i] >= sum * 1.0 / offset) {
                ans++;
            }
        }
        return ans;
    }

    @Test
    public void test09() {
        System.out.println(minCost(new int[]{1, 2, 3}));
        System.out.println(minCost(new int[]{3, 3, 3, 6, 3, 3}));
        System.out.println(minCost(new int[]{3, 1, 3, 3, 3, 3, 6, 3, 3}));
    }

    public long minCost(int[] nums) {
        int n = nums.length;
        long ans = Long.MAX_VALUE;
        int start = 0;
        for (int i = 0; i < n; i++) {
            int x = nums[i];
            if (i == n - 1 || x != nums[i + 1]) { // i 是连续相同段的末尾
                if (i > 0 && start < n - 1) { // 这一段不能只有 nums[0] 或者只有 nums[n-1]
                    ans = Math.min(ans, (long) (start + n - i - 1) * x);
                }
                start = i + 1; // 下一段的开始位置
            }
        }
        return ans;
    }

    //  i * nums[i]
    //  (n - i - 1) * nums[i]
    public long minCost11(int[] nums) {
        // 用来记录连续串的开始和结束位置
        int from = 0, to = 0;
        int maxFrom = 0, maxTo = 0;
        int maxLength = 0;
        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[to] != nums[i]) {
                // 计算最长长度
                if (to - from >= maxLength) {
                    maxFrom = from;
                    maxTo = to;
                    maxLength = to - from;
                }
                from = i;
            }
            to = i;
        }
        System.out.printf("from: %s, to: %s\n", maxFrom, maxTo);
        return (long) maxFrom * nums[maxFrom] + (long) (nums.length - maxTo - 1) * nums[maxTo];
    }


    @Test
    public void test10() {
        System.out.println(decodeString("3[a]2[bc]"));
        System.out.println(decodeString("3[a2[c]]"));
        System.out.println(decodeString("1[a1[c1[okk]]]"));
        System.out.println(decodeString("2[abc]3[cd]ef"));
        System.out.println(decodeString("3[a2[c]]2[abc]"));
    }


    public String decodeString(String s) {
        Stack<Integer> countStack = new Stack<>();
        Stack<StringBuilder> strStack = new Stack<>();
        StringBuilder cur = new StringBuilder();
        int num = 0;

        for (char ch : s.toCharArray()) {
            if (Character.isDigit(ch)) {
                num = num * 10 + (ch - '0');          // 多位数
            } else if (ch == '[') {
                countStack.push(num);
                strStack.push(cur);
                num = 0;
                cur = new StringBuilder();             // 重置，处理括号内
            } else if (ch == ']') {
                int count = countStack.pop();
                StringBuilder prev = strStack.pop();
                prev.append(cur.toString().repeat(count));
                cur = prev;                            // 拼回外层
            } else {
                cur.append(ch);                        // 普通字母
            }
        }
        return cur.toString();
    }

    @Test
    public void test11() {
        System.out.println(longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
    }


    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int ans = 0;
        for (Integer num : set) {
            // 如果num-1在集合里，说明不是最小值
            if (set.contains(num - 1)) {
                continue;
            }
            int cnt = 0;
            // 找到最小值了
            while (set.contains(num)) {
                cnt++;
                num++;
            }
            ans = Math.max(ans, cnt);
        }
        return ans;
    }

    @Test
    public void test12() {
        System.out.println(findLengthOfLCIS(new int[]{1, 3, 5, 4, 7}));
    }


    public int findLengthOfLCIS(int[] nums) {
        int ans = Integer.MIN_VALUE;
        int cnt = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] > nums[i - 1]) {
                cnt++;
            } else {
                ans = Math.max(ans, cnt);
                cnt = 1;
            }
        }
        return Math.max(ans, cnt);
    }
}
