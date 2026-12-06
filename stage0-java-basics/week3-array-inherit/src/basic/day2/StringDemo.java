package basic.day2;

/**
 * 第6章 String 常用 API 练习
 * 重点：String 是不可变对象，所有"修改"方法其实都返回新字符串，原串不变
 *
 * 方法速查（下标从 0 开始，和 charAt 一样）：
 * - length()            → 字符个数
 * - charAt(i)           → 第 i 个字符
 * - substring(a, b)     → 截取 [a, b) 左闭右开，含 a 不含 b
 * - substring(a)        → 从 a 截到最后
 * - indexOf("xx")       → 第一次出现的下标，找不到返回 -1
 * - equals("xx")        → 内容是否完全相同（比较字符串必须用它，不能用 ==）
 * - toUpperCase()       → 转大写，返回新串
 * - trim()              → 去掉首尾空格
 */
public class StringDemo {

    public static void main(String[] args) {
        String s = "Hello Java";

        // 1. 长度：打印 s 的字符个数（Hello Java 中间有空格，共 10 个）
        // 在这里写：System.out.println("长度：" + ???);
        System.out.println("长度：" + s.length());

        // 2. 取字符：打印下标 0 和 下标 6 的字符（应该是 H 和 J）
        // 在这里写：System.out.println("首字符：" + ???);
        System.out.println("首字符：" + s.charAt(0));
        System.out.println("第6个：" + s.charAt(6));

        // 3. 截取：打印 substring(0, 5)，猜猜得到什么
        // 在这里写
        System.out.println("截取[0,5)：" + s.substring(0, 5));

        // 4. 查找：打印 "Java" 在 s 中的起始下标
        // 在这里写
        System.out.println("Java 的位置：" + s.indexOf("Java"));

        // 5. 比较：用 equals 判断 s 是否等于 "Hello Java"（应该 true）
        // 在这里写
        System.out.println("内容相等？" + s.equals("Hello Java"));

        // 6. 转大写：打印 s 的大写形式，然后打印 s 本身，观察 s 有没有被改变
        // 在这里写
        String upper = s.toUpperCase();
        System.out.println("大写：" + upper);
        System.out.println("原串：" + s + "  ← 注意它没变");

        // ---- 以下是 String 不可变的经典演示，直接看结论 ----
        String name = "  Asion31  ";
        System.out.println("不去空格：[" + name + "]");
        System.out.println("去空格后：[" + name.trim() + "]");
        System.out.println("原串还在：[" + name + "]");
    }
}
