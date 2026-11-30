package algorithm.day5;

import java.util.Arrays;

/**
 * LeetCode 448 找到所有数组中消失的数字
 * 知识点：标记/计数数组、下标与数值映射
 * 思路：
 * 1. n = nums.length，开长度 n+1 的 count 数组，下标对应数字 1~n
 * 2. 遍历 nums，count[num]++ 统计出现次数
 * 3. 从 1 到 n 检查，count[i]==0 的就是消失的数字，收集进结果数组
 */
public class FindDisappearedNumbers {
    public int[] findDisappearedNumbers(int[] nums) {
        int n = nums.length;
        int[] count = new int[n + 1];

        // 1. 统计每个数字出现次数
        for (int num : nums) {
            count[num]++;
        }

        // 2. 先数有几个消失的数字，确定结果数组长度
        int countMiss = 0;
        for (int i = 1; i <= n; i++) {
            if (count[i] == 0) {
                countMiss++;
            }
        }

        // 3. 收集消失的数字
        int[] ans = new int[countMiss];
        int idx = 0;
        for (int i = 1; i <= n; i++) {
            if (count[i] == 0) {
                ans[idx] = i;
                idx++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        FindDisappearedNumbers sol = new FindDisappearedNumbers();
        int[] nums1 = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println("预期[5,6] 实际：" + Arrays.toString(sol.findDisappearedNumbers(nums1)));
        int[] nums2 = {1, 1};
        System.out.println("预期[2] 实际：" + Arrays.toString(sol.findDisappearedNumbers(nums2)));
    }
}
