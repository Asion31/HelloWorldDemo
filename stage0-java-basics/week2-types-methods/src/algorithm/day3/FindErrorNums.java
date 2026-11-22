package algorithm.day3;

import java.util.Arrays;

/**
 * LeetCode 645 错误的集合
 * 知识点：计数数组、下标与数值映射
 * 思路：
 * 1. n为数组长度，创建count数组大小n+1，下标直接对应数字1~n
 * 2. 遍历nums，统计每个数字出现次数
 * 3. 遍历1~n，count[i]==2 为重复数字；count[i]==0为丢失数字
 */
public class FindErrorNums {
    public int[] findErrorNums(int[] nums) {
        int n = nums.length;
        int[] count = new int[n + 1];
        int dup = 0;
        int miss = 0;

        // 1.统计出现次数
        for (int i = 0; i < n; i++) {
            count[nums[i]]++;
        }

        // 2.找出重复、丢失
        for (int i = 1; i <= n; i++) {
            if(count[i]==2){
                dup = i;
            }
            if(count[i]==0){
                miss = i;
            }
        }
        return new int[]{dup, miss};
    }

    public static void main(String[] args) {
        FindErrorNums sol = new FindErrorNums();
        int[] nums1 = {1,2,2,4};
        System.out.println("用例1，预期[2,3]，实际：" + Arrays.toString(sol.findErrorNums(nums1)));

        int[] nums2 = {1,1};
        System.out.println("用例2，预期[1,2]，实际：" + Arrays.toString(sol.findErrorNums(nums2)));

        int[] nums3 = {3,1,3,4};
        System.out.println("用例3，预期[3,2]，实际：" + Arrays.toString(sol.findErrorNums(nums3)));
    }
}
