package algorithm.day3;
import java.util.Arrays;

/**
 * LeetCode 1365 有多少小于当前数字的数字
 * 知识点：双重循环、数组统计
 * 思路：
 * 1. 创建结果数组，和原数组一样长
 * 2. i遍历每一个元素；j遍历全部元素，对比 nums[j] < nums[i]
 * 3. 满足条件，结果数组对应位置计数+1
 */
public class SmallerNumbersThanCurrent {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(nums[j] < nums[i]){
                    ans[i]++;
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        SmallerNumbersThanCurrent sol = new SmallerNumbersThanCurrent();
        int[] nums1 = {8,1,2,2,3};
        System.out.println("预期 [4,0,1,1,3]，实际：" + Arrays.toString(sol.smallerNumbersThanCurrent(nums1)));
        int[] nums2 = {7,7,7,7};
        System.out.println("预期 [0,0,0,0]，实际：" + Arrays.toString(sol.smallerNumbersThanCurrent(nums2)));
    }
}
