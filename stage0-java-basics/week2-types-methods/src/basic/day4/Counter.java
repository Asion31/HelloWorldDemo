package basic.day4;

/**
 * 第4章 实例变量与局部变量差别对比
 * 知识点：
 * 1. 实例变量（成员变量）属于对象，对象活着它就一直在，多次调用累加
 * 2. 局部变量写在方法里，方法一结束就销毁，下次调用重新从初始值开始
 */
public class Counter {
    private int total = 0;   // 实例变量：属于对象

    public void addLocal(int x) {
        int sum = 0;         // 局部变量：每次调用都新建
        sum = sum + x;
        System.out.println("局部变量 sum = " + sum);
    }

    public void addInstance(int x) {
        total = total + x;   // 改的是实例变量，值会保留
        System.out.println("实例变量 total = " + total);
    }

    public static void main(String[] args) {
        Counter counter = new Counter();
        counter.addLocal(10);
        counter.addLocal(20);
        counter.addInstance(10);
        counter.addInstance(20);
    }
}
