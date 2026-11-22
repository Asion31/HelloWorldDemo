package algorithm.day4;

import java.util.Arrays;

/**
 * LeetCode 1365 有多少小于当前数字的数字 优化版 计数+前缀和
 * 知识点：计数数组、前缀和，时间复杂度 O(n)
 * 约束条件：0 ≤ nums[i] ≤ 100
 * 步骤：
 * 1.count数组统计每个数字出现次数
 * 2.求前缀和：prefix[x]代表有多少数字小于x
 * 3.遍历原数组，直接查表得到答案
 */
public class SmallerNumbersThanCurrentBetter {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int[] count = new int[101];
        // 1.统计每个数字出现多少次
        for (int num : nums) {
            count[num]++;
        }

        // 2.前缀和，prefix[x] = 小于x的数字总数量，直接复用count数组
        for (int x = 1; x <= 100; x++) {
            count[x] = count[x] + count[x - 1];
        }

        // 3.生成结果
        int n = nums.length;
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            int cur = nums[i];
            if (cur == 0) {
                ans[i] = 0;
            } else {
                ans[i] = count[cur - 1];
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        SmallerNumbersThanCurrentBetter sol = new SmallerNumbersThanCurrentBetter();
        int[] nums1 = {8, 1, 2, 2, 3};
        System.out.println("预期 [4,0,1,1,3]，实际：" + Arrays.toString(sol.smallerNumbersThanCurrent(nums1)));
        int[] nums2 = {7, 7, 7, 7};
        System.out.println("预期 [0,0,0,0]，实际：" + Arrays.toString(sol.smallerNumbersThanCurrent(nums2)));
    }
}
