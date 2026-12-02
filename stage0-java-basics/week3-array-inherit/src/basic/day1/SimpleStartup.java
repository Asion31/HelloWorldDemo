package basic.day1;

/**
 * Head First Java 第5章 Sink a Startup 一维小游戏（简化版）
 * 知识点：类与成员变量、数组存位置、增强for遍历、break、方法返回值、测试代码
 * 规则：
 * - locationCells 保存被占用的 3 个格子位置
 * - checkYourself(guess)：没猜中返回 miss，猜中未全中返回 hit，3 个全中返回 kill
 */
public class SimpleStartup {
    private int[] locationCells;
    private int numOfHits = 0;

    // 游戏方传入占用位置
    public void setLocationCells(int[] loc) {
        locationCells = loc;
    }

    // 检查一次猜测的结果
    public String checkYourself(int guess) {
        String result = "miss";

        // 遍历位置数组，判断 guess 是否命中
        for (int cell : locationCells) {
            // 在这里写：
            // 1. cell == guess 时 numOfHits++
            // 2. 命中次数 == 位置长度 → result = "kill"，否则 result = "hit"
            // 3. 命中后 break
            if (cell == guess) {
                numOfHits++;
                if (numOfHits == locationCells.length) {
                    result = "kill";
                } else {
                    result = "hit";
                }
                break;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        SimpleStartup startup = new SimpleStartup();
        startup.setLocationCells(new int[]{2, 5, 9});

        int[] guesses = {2, 5, 3, 9};
        for (int guess : guesses) {
            System.out.println("猜测 " + guess + " → " + startup.checkYourself(guess));
        }
    }
}
