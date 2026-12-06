package algorithm.day2;

/**
 * LeetCode 14 最长公共前缀
 * 知识点：字符串数组遍历、charAt 逐列比较、String 拼接
 * 思路（纵向扫描）：
 * 1. 先求所有字符串里的最短长度 min，因为公共前缀不可能超过最短的那一个
 * 2. 以 strs[0] 当"基准串"，一列一列往右看（列号 j = 0,1,2,...）
 * 3. 每一列 j：拿 strs[0] 的第 j 个字符，和其余所有字符串的第 j 个字符比
 *    - 全都相同 → 这个字符属于公共前缀，接上
 *    - 只要有一个不同 → 立刻停，返回已收集的部分
 * 4. 如果中途遇到空字符串，直接返回 ""
 */
public class LongestCommonPrefix {

    public String longestCommonPrefix(String[] strs) {
        // 空数组保护
        if (strs == null || strs.length == 0) {
            return "";
        }

        // 第一步：求最短长度 min
        int min = strs[0].length();
        for (int i = 1; i < strs.length; i++) {
            if (strs[i].length() < min) {
                min = strs[i].length();
            }
        }

        StringBuilder prefix = new StringBuilder();//建一个空盒子

        // 第二步：一列一列比较，列号 j 从 0 到 min-1（共 min 列）
        for (int j = 0; j < min; j++) {

            // 取基准串第 j 列的那个字符
            char c = strs[0].charAt(j);

            // 拿其余每个字符串的第 j 列来比，发现不一致立刻返回
            for (int k = 1; k < strs.length; k++) {
                if (strs[k].charAt(j) != c) {
                    return prefix.toString();// 转成string
                }
            }

            // 内层循环走完都没返回，说明这一列全员一致
            prefix.append(c); // 全员一致，收下这个字符，append追加

        }

        return prefix.toString();// 转成string
    }

    public static void main(String[] args) {
        LongestCommonPrefix sol = new LongestCommonPrefix();
        System.out.println(sol.longestCommonPrefix(new String[]{"flower", "flow", "flight"}) + " <- 期望 fl");
        System.out.println(sol.longestCommonPrefix(new String[]{"dog", "racecar", "car"}) + " <- 期望 (空串)");
        System.out.println(sol.longestCommonPrefix(new String[]{"a"}) + " <- 期望 a");
        System.out.println(sol.longestCommonPrefix(new String[]{"ab", "a"}) + " <- 期望 a");
    }
}
