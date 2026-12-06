package algorithm.day2;

/**
 * LeetCode 13 罗马数字转整数
 * 知识点：字符串遍历 charAt、相邻字符比较、switch 取值
 * 规则：
 * - 通常小数在大数右边，直接相加，如 XII = 10+1+1
 * - 特例：小数在大数左边，要减去它，如 IV = 5-1，IX = 10-1
 * 统一规律：
 * - 看当前字符和右边字符比：当前值 < 右边值 → 减当前值；否则 → 加当前值
 * - 最后一个字符没有右边，直接加
 */
public class RomanToInt {

    // 单个罗马字符对应的数值（switch 按字符匹配返回对应数字）
    private static int value(char c) {
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default: return 0;
        }
    }

    public int romanToInt(String s) {
        int sum = 0;
        int n = s.length();

        for (int i = 0; i < n; i++) {
            int cur = value(s.charAt(i));

            // 不是最后一个字符，且当前值 < 右边值 → 减；否则 → 加
            if (i < n - 1 && cur < value(s.charAt(i + 1))) {
                sum -= cur;
            } else {
                sum += cur;
            }

        }

        return sum;
    }

    public static void main(String[] args) {
        RomanToInt sol = new RomanToInt();
        System.out.println("III → " + sol.romanToInt("III"));          // 3
        System.out.println("IV → " + sol.romanToInt("IV"));            // 4
        System.out.println("IX → " + sol.romanToInt("IX"));            // 9
        System.out.println("LVIII → " + sol.romanToInt("LVIII"));       // 58
        System.out.println("MCMXCIV → " + sol.romanToInt("MCMXCIV"));   // 1994
    }
}
