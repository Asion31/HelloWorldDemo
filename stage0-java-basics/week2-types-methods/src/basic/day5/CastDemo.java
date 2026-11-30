package basic.day5;

/**
 * 第5章 基本类型转换练习
 * 知识点：自动加宽、强制窄化、(类型) 强转、小数截断规则
 */
public class CastDemo {
    public static void main(String[] args) {
        // 1. 自动加宽：int → double，不用强转
        int i = 10;
        double d = i;
        System.out.println("int 10 → double：" + d);

        // 2. 强制窄化：double → int，必须写 (int)，小数直接砍掉
        double pi = 3.99;
        int a = (int) pi;
        System.out.println("double 3.99 → int：" + a);

        // 3. 你自己填：5.8 强转成 int，结果是多少？
        double x = 5.8;
        int b = (int)x;// 在这里写强转
                System.out.println("5.8 → int：" + b);

        // 4. long → short 也是窄化，需要强转
        long l = 100;
        short s = (short) l;
        System.out.println("long 100 → short：" + s);
    }
}
