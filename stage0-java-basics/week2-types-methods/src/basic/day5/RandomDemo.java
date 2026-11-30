package basic.day5;

/**
 * 第5章 Math.random() 练习
 * 知识点：随机小数转随机整数、范围公式
 */
public class RandomDemo {
    public static void main(String[] args) {
        // 生成 5 个 0~9 的随机整数
        for (int i = 0; i < 5; i++) {
            int r = (int) (Math.random() * 10);
            System.out.println("0~9 随机数：" + r);
        }

        // 你自己写：生成 1~10 的随机整数
        // 提示：0~9 再加 1
        // int r2 =
        for(int j=0;j<5;j++){
            int r2=(int) (Math.random() * 10) +1;
            System.out.println("1~10 随机数：" + r2);
        }
    }
}
