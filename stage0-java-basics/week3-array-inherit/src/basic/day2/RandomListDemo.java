package basic.day2;

import java.util.ArrayList;

/**
 * Day2 综合小练习：随机数 + ArrayList + Math
 *
 * 需求：
 * 1. 建一个 ArrayList<Integer>
 * 2. 随机生成 5 个 1~50 的整数，add 进列表
 * 3. 打印整个列表
 * 4. 打印最大值、最小值、平均值
 *
 * 提示：
 * - 随机 1~50：(int) (Math.random() * 50) + 1
 * - 最大值初始化：可以先取 list.get(0)，然后循环里用 Math.max 更新
 * - 平均值：先求 total（int），再 total / list.size()
 */
public class RandomListDemo {

    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();

        // 1+2. 循环 5 次，每次生成随机数并 add 进 list
        for (int i = 0; i < 5; i++) {
            // 在这里写
            int num1=(int)(Math.random()*50+1);
            list.add(num1);
        }

        // 3. 打印列表
        System.out.println("列表：" + list);

        // 4. 求最大值、最小值、总和
        int max = list.get(0);
        int min = list.get(0);
        int total = 0;

        for (int num : list) {
            // 在这里写：更新 max、min、累加 total
            max=Math.max(max,num);
            min=Math.min(min,num);
            total+=num;
        }

        System.out.println("最大值：" + max);
        System.out.println("最小值：" + min);
        System.out.println("平均值：" + (total / list.size()));
    }
}
