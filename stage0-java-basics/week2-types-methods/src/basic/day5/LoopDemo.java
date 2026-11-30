package basic.day5;

/**
 * 第5章 增强 for 与 break 练习
 * 知识点：foreach 遍历、下标计数器、break 跳出循环
 */
public class LoopDemo {
    public static void main(String[] args) {
        int[] nums = {4, 7, 2, 9, 5};
        int target = 9;
        int index = 0;   // foreach 拿不到下标，自己用计数器数

        // 用增强 for 遍历：遇到 target 就打印位置并 break
        for (int num : nums) {
            // 在这里写：判断 num == target，打印后 break
            // 没找到就 index++
            if(num == target){
                System.out.println("找到" + target + "，位置：" + index);
                break;
            }
            else{
                index++;
            }
        }
    }
}
