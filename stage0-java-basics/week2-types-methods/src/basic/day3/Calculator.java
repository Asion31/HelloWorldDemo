package basic.day3;

/**
 * Head-First Java 第4章 方法与参数、返回值、方法重载练习
 * 知识点：
 * 1. 有参方法：调用时传实参，方法里用形参接
 * 2. 返回值：return 把结果交回给调用处，void 表示不交回
 * 3. 方法重载：同名方法，参数列表（类型或个数）不同，编译器按参数类型自动选
 */
public class Calculator {

    // 1. int 版本加法：返回 a + b
    public int add(int a, int b) {
        return a+b;
    }

    // 2. double 版本加法（重载）
    public double add(double a, double b) {
        return a+b;
    }

    // 3. 返回较大值
    public int max(int a, int b) {
        if(a > b){
            return a;
        }else{
            return b;
        }
    }

    // 4. void 方法：只打印，不返回
    public void printResult(String label, int value) {
        System.out.println(label + " = " + value);

    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("int加法：" + c.add(3, 4));
        System.out.println("double加法：" + c.add(2.5, 1.5));
        System.out.println("较大值：" + c.max(8, 3));
        c.printResult("总分", 88);

        System.out.println(c.add(1, 2));        // 会走哪个版本？
        System.out.println(c.add(1, 2.0));      // 会走哪个版本？
        System.out.println(c.max(c.add(2, 3), c.add(4, 1)));  // 嵌套调用，结果是多少？

    }
}
