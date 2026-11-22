package com.day.day_2026_11;

import org.junit.jupiter.api.Test;

import java.util.*;
import java.util.concurrent.Semaphore;

/**
 *
 *
 * @author Eureka <liangfengyuan1024@gmail.com>
 * @since 2026/11/8 16:34
 */
public class D05 {

    @Test
    public void test01() {
        System.out.println(rob(new int[]{1, 2, 3, 1}));
    }

    public int rob(int[] nums) {
        int[] f = new int[nums.length + 2];
        for (int i = 0; i < nums.length; i++) {
            f[i + 2] = Math.max(f[i] + nums[i], f[i + 1]);
        }
        return f[nums.length + 1];
    }


    @Test
    public void test02() {
        System.out.println(findTargetSumWays(new int[]{1, 1, 1, 1, 1}, 3));
    }

    int result = 0;
    Map<String, Integer> memo = new HashMap<>();

    private int[] nums;
    private int target;

    public int findTargetSumWays(int[] nums, int target) {
        this.nums = nums;
        this.target = target;
        return dfs(0, 0);
    }

    private int dfs(int n, int sum) {
        if (n == nums.length) {
            return sum == target ? 1 : 0;
        }
        String key = n + "," + sum;          // 状态 = (下标, 当前和)
        Integer cached = memo.get(key);
        if (cached != null) return cached;

        int res = dfs(n + 1, sum + nums[n])   // 选正
                + dfs(n + 1, sum - nums[n]);  // 选负
        memo.put(key, res);
        return res;
    }

    @Test
    public void test03() {
        System.out.println(findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));
    }

    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>((a, b) -> b - a);
        for (int num : nums) {
            maxHeap.add(num);
        }
        for (int i = 0; i < k - 1; i++) {
            maxHeap.poll();
        }
        return maxHeap.poll();
    }

    @Test
    public void test04() {
        System.out.println(findKthNumber(13, 2));
    }

    public int findKthNumber(int n, int k) {
        PriorityQueue<String> queue = new PriorityQueue<>();
        for (int i = 1; i <= n; i++) {
            queue.offer(i + "");
        }
        for (int i = 0; i < k - 1; i++) {
            queue.poll();
        }
        return Integer.parseInt(queue.poll());
    }

    @Test
    public void test05() {
        System.out.println(Arrays.toString(twoSum(new int[]{5, 25, 75}, 100)));
    }

    public int[] twoSum(int[] numbers, int target) {
        int left = 0, right = numbers.length - 1;
        while (left <= right) {
            int n = numbers[left] + numbers[right];
            if (n > target) {
                right--;
            } else if (n < target) {
                left++;
            } else {
                return new int[]{left, right};
            }
        }
        return null;
    }


    @Test
    public void test06() {
        System.out.println(longestMonotonicSubarray(new int[]{1, 4, 3, 3, 2}));
        System.out.println(longestMonotonicSubarray(new int[]{1}));
        System.out.println(longestMonotonicSubarray(new int[]{1, 3}));
        System.out.println(longestMonotonicSubarray(new int[]{3, 3, 3, 3}));
        System.out.println(longestMonotonicSubarray(new int[]{1, 1, 5}));
    }


    public int longestMonotonicSubarray(int[] nums) {
        if (nums.length == 1) {
            return 1;
        }
        int left = 0;
        int max = 1;
        int cnt = nums[1] - nums[0];
        Boolean isUp = cnt == 0 ? null : cnt > 1;
        for (int right = 1; right < nums.length; right++) {
            int offset = nums[right] - nums[right - 1];
            if (offset == 0) {
                left = right;
                isUp = null;
            } else {
                if ((offset > 0 && Boolean.FALSE.equals(isUp)) || (offset < 0 && Boolean.TRUE.equals(isUp))) {
                    left = right - 1;
                }
                isUp = offset > 0;
            }
            max = Math.max(max, right - left + 1);
        }
        return max;
    }


    @Test
    public void test07() {
        System.out.println(minimumSumSubarray(Arrays.asList(7, 3), 2, 2));
        // -12, 8
        // 0 -12 -4
        // num[0] num[1]
        // pre[1+0] - pre[0], pre[1+1] - pre[1]
        System.out.println(minimumSumSubarray(Arrays.asList(-12, 8), 1, 1));
        // 25 -9
        // 0 25 16
        System.out.println(minimumSumSubarray(Arrays.asList(25, -9), 1, 1));
    }


    // 3, -2, 1, 4
    // 0 3 1 2 4
    // num[i] + num[...j] = num[j] - num[i-1] = pre[j+1] - pre[i]
    // num[i] = num[i + 1] - num[i]
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int[] preSum = new int[nums.size() + 1];
        int[] arr = nums.stream().mapToInt(Integer::intValue).toArray();
        preSum[0] = 0;
        int ans = Integer.MAX_VALUE;
        for (int i = 1; i <= nums.size(); i++) {
            preSum[i] = preSum[i - 1] + arr[i - 1];
        }
        // 0 - 2, 1 - 3, 2 - 4
        // 0 - 3, 1 - 4
        // pre[2+1] - pre[0], pre[3+1] - pre[1], pre[4+1] - pre[2]
        // pre[3+1] - pre[0], pre[4+1] - pre[1]
        for (int left = 0; left < nums.size(); left++) {
            // 右端点需要满足两条约束条件
            // 1. l ≤ right - left + 1 ≤ r => l + left - 1 <= right <= r + left - 1
            // 2. 数组越界 right <= n - 1
            // 取交集  l + left - 1 <= right <= Math.min(n - 1, r + left - 1)
            for (int right = left + l - 1; right <= Math.min(nums.size() - 1, r + left - 1); right++) {
                int sum = preSum[right + 1] - preSum[left];
                if (sum > 0) {
                    ans = Math.min(ans, sum);
                }
            }
        }
        return ans == Integer.MAX_VALUE ? -1 : ans;
    }


    @Test
    public void test08() {
        System.out.println(removeKdigits("1432219", 3));
        System.out.println(removeKdigits("10200", 1));
        System.out.println(removeKdigits("10", 2));
        System.out.println(removeKdigits("10", 1));
    }


    // 1432219 没有0，移除最大的
    // 10200 如果有0，从左到右移除
    public String removeKdigits(String num, int k) {
        Stack<Character> stack = new Stack<>();
        char[] chars = num.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            for (; !stack.isEmpty() && stack.peek() > chars[i] && k > 0; k--) {
                stack.pop();
            }
            stack.push(chars[i]);
        }
        while (k > 0 && !stack.isEmpty()) {
            stack.pop();
            --k;
        }
        StringBuilder sb = new StringBuilder();
        for (Character ch : stack) {
            if (sb.length() == 0 && ch == '0') {
                continue;
            }
            sb.append(ch);
        }
        String ans = sb.toString();
        return ans.isEmpty() ? "0" : ans;
    }


    @Test
    public void test09() {
        System.out.println(canJump(new int[]{3, 2, 1, 0, 4}));
        System.out.println(canJump(new int[]{2, 3, 1, 1, 4}));
    }

    // 2, 3, 1, 1, 4 => 加起来等于 4
    // 1 + 3
    // 2 + 1 + 1
    //
    // 3, 2, 1, 0,  4 => len = 4
    public boolean canJump(int[] nums) {
        int maxReach = 0;
        for (int i = 0; i < nums.length - 1; i++) {
            if (i > maxReach) {
                return false;
            }
            maxReach = Math.max(maxReach, nums[i] + i);
            if (maxReach >= nums.length - 1) {
                return true;
            }
        }
        return maxReach >= nums.length - 1;
    }


    @Test
    public void test10() {
        // 2, 3, 1, 1, 4
        // 0  1  2  3  4
        // 2  4  3  4  0
        System.out.println(jump(new int[]{2, 3, 1, 1, 4}));
        System.out.println(jump(new int[]{3, 0, 2, 1, 2}));
    }

    // 先贪心找从左到右，离终点最远的跳跃点
    public int jump(int[] nums) {
        int cnt = 0;
        int index = nums.length - 1;
        while (index > 0) {
            for (int i = 0; i < index; i++) {
                if (i + nums[i] >= index) {
                    index = i;
                    cnt++;
                    break;
                }
            }
        }
        return cnt;
    }

    @Test
    public void test11() {
        // 4, 2, 3, 0, 3, 1, 2
        // i + arr[i] 或者 i - arr[i]
        // 4, 6
        // index = 4, 1, 7
        System.out.println(canReach(new int[]{4, 2, 3, 0, 3, 1, 2}, 5));
        // 3, 0, 2, 1, 2
        // 0  1  2  3  4
        // 3  1  4  4  6
        // i + arr[i] 或者 i - arr[i]
        //
        System.out.println(canReach(new int[]{3, 0, 2, 1, 2}, 2));
    }

    public boolean canReach(int[] arr, int start) {
        Queue<Integer> q = new LinkedList<>();
        q.offer(start);
        boolean[] visited = new boolean[arr.length];
        visited[start] = true;
        while (!q.isEmpty()) {
            Integer index = q.poll();
            // i + arr[i] 或者 i - arr[i]
            int r = index + arr[index];
            int l = index - arr[index];
            if ((r < arr.length && arr[r] == 0) || (l >= 0 && arr[l] == 0)) {
                return true;
            }
            // 找过的就不放进去了
            if (r < arr.length && !visited[r]) {
                q.offer(r);
                visited[r] = true;
            }
            if (l >= 0 && !visited[l]) {
                q.offer(l);
                visited[l] = true;
            }
        }
        return false;
    }

    @Test
    public void test12() {
        System.out.println(numOfSubarrays(new int[]{1, 3, 5}));
        // 1,2,3,4,5,6,7
        System.out.println(numOfSubarrays(new int[]{1, 2, 3, 4, 5, 6, 7}));
    }

    public int numOfSubarrays(int[] arr) {
        int[] pre = new int[arr.length + 1];
        pre[0] = 0;
        for (int i = 0; i < arr.length; i++) {
            pre[i + 1] = pre[i] + arr[i];
        }
        int ans = 0;
        int oddCnt = 0;
        int evenCnt = 0;
        final int MOD = ((int) Math.pow(10.0, 9.0) + 7);
        for (int n : pre) {
            if (n % 2 == 0) {
                ans += oddCnt;
                evenCnt++;
            } else {
                ans += evenCnt;
                oddCnt++;
            }
            ans %= MOD;
        }
        return ans % MOD;
    }

    @Test
    public void test13() throws InterruptedException {
        FooBar fooBar = new FooBar(2);
        new Thread(() -> {
            try {
                fooBar.foo(() -> System.out.print("foo"));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();

        new Thread(() -> {
            try {
                fooBar.bar(() -> System.out.print("bar"));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }).start();
    }


    class FooBar {
        private int n;
        private final Semaphore fooSem = new Semaphore(1);
        private final Semaphore barSem = new Semaphore(0);

        public FooBar(int n) {
            this.n = n;
        }

        public void foo(Runnable printFoo) throws InterruptedException {

            for (int i = 0; i < n; i++) {
                fooSem.acquire();
                // printFoo.run() outputs "foo". Do not change or remove this line.
                printFoo.run();
                barSem.release();
            }
        }

        public void bar(Runnable printBar) throws InterruptedException {

            for (int i = 0; i < n; i++) {
                barSem.acquire();
                // printBar.run() outputs "bar". Do not change or remove this line.
                printBar.run();
                fooSem.release();
            }
        }
    }
}
