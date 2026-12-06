package basic.day2;

import java.util.ArrayList;

/**
 * 第6章 ArrayList 入门
 * 要点：数组长度固定，ArrayList 长度可变，想加就加、想删就删
 *
 * 方法速查：
 * - new ArrayList<>()      → 建一个空的可变列表
 * - add(元素)              → 加到末尾
 * - add(下标, 元素)        → 插到指定位置，后面元素往后挤
 * - get(下标)              → 取元素
 * - set(下标, 新值)        → 改元素
 * - size()                → 元素个数（注意不是 length()！）
 * - remove(下标)           → 按位置删
 * - contains(元素)         → 是否包含，返回 boolean
 * - isEmpty()             → 是否为空
 *
 * 坑：泛型里只能写包装类！
 *   ArrayList<int>      ❌ 编译错误
 *   ArrayList<Integer>  ✅ 基本类型用对应的包装类
 */
public class ArrayListDemo {

    public static void main(String[] args) {
        // 建一个装字符串的列表
        ArrayList<String> names = new ArrayList<>();

        // 1. 依次加入 "张三"、"李四"、"王五"
        // 在这里写
        names.add("张三");
        names.add("李四");
        names.add("王五");

        // 2. 打印列表内容和个数
        // 在这里写
        System.out.println("列表：" + names);
        System.out.println("个数：" + names.size());

        // 3. 取下标 1 的元素（应该是 李四）
        // 在这里写
        System.out.println("下标1：" + names.get(1));

        // 4. 把下标 0 改成 "赵六"，再打印整个列表
        // 在这里写
        names.set(0, "赵六");
        System.out.println("改后：" + names);

        // 5. 在列表末尾追加 "孙七"，打印个数
        // 在这里写
        names.add("孙七");
        System.out.println("追加后个数：" + names.size());

        // 6. 删掉下标 2 的元素（王五），打印列表
        // 在这里写
        names.remove(2);
        System.out.println("删后：" + names);

        // 7. 判断是否包含 "李四"（应该是 true）
        // 在这里写
        System.out.println("包含李四？" + names.contains("李四"));

        // 8. 用增强 for 遍历打印每个名字
        // 在这里写
        for (String name : names) {
            System.out.println("  " + name);
        }

        // ---- 数字列表：注意泛型写 Integer ----
        ArrayList<Integer> scores = new ArrayList<>();
        scores.add(90);
        scores.add(85);
        scores.add(77);

        int sum = 0;
        for (int score : scores) {   // 遍历时可以自动拆箱成 int
            sum += score;
        }
        System.out.println("总分：" + sum + "，平均：" + (sum / scores.size()));
    }
}
