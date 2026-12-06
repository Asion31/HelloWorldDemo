package basic.day2;

/**
 * 第6章 Math 工具类练习
 * 要点：Math 里的方法都是 static，直接类名点方法调用，不需要 new 对象
 *
 * 方法速查：
 * - Math.abs(x)      → 绝对值
 * - Math.max(a, b)   → 两个数里较大的
 * - Math.min(a, b)   → 两个数里较小的
 * - Math.pow(a, b)   → a 的 b 次方，返回 double
 * - Math.sqrt(x)     → 平方根，返回 double
 * - Math.round(x)    → 四舍五入取整，返回 long
 * - Math.random()    → [0.0, 1.0) 之间的随机小数，不含 1.0
 */
public class MathDemo {

    public static void main(String[] args) {
        // 1. 绝对值：打印 -7 的绝对值（应该是 7）
        // 在这里写
        System.out.println("|-7| = " + Math.abs(-7));

        // 2. 最大值 / 最小值：打印 3 和 9 里大的、小的
        // 在这里写
        System.out.println("max = " + Math.max(3, 9));
        System.out.println("min = " + Math.min(3, 9));

        // 3. 次方：打印 2 的 10 次方（应该是 1024.0，注意是 double）
        // 在这里写
        System.out.println("2^10 = " + Math.pow(2, 10));

        // 4. 平方根：打印 81 的平方根（应该是 9.0）
        // 在这里写
        System.out.println("sqrt(81) = " + Math.sqrt(81));

        // 5. 四舍五入：打印 3.6 和 3.4 四舍五入的结果
        // 在这里写
        System.out.println("round(3.6) = " + Math.round(3.6));
        System.out.println("round(3.4) = " + Math.round(3.4));

        // 6. 随机数：得到一个 1~100 的随机整数，打印出来
        // 公式：(int) (Math.random() * 范围) + 最小值的偏移
        // 在这里写
        int randomNum = (int) (Math.random() * 100) + 1;
        System.out.println("随机 1~100：" + randomNum);

        // 补充：Math.PI 是圆周率常量
        System.out.println("PI = " + Math.PI);
    }
}
