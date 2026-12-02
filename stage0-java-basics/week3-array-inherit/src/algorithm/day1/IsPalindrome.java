package algorithm.day1;

/**
 * LeetCode 9 回文数
 * 知识点：取模取个位、整除去个位、数字反转、边界判断
 * 思路：
 * 1. 负数直接不是回文，返回 false
 * 2. 先保存原始数字 original，循环把 x 反转到 rev
 * 3. 反转结果和 original 比较，相等就是回文
 */
public class IsPalindrome {
    public boolean isPalindrome(int x) {
        if (x < 0) {
            return false;
        }

        int original = x;
        int rev = 0;

        while (x > 0) {
            rev = rev * 10 + x % 10;
            x = x / 10;
        }

        return rev == original;
    }

    public static void main(String[] args) {
        IsPalindrome sol = new IsPalindrome();
        System.out.println("121 → " + sol.isPalindrome(121));    // true
        System.out.println("-121 → " + sol.isPalindrome(-121));  // false
        System.out.println("10 → " + sol.isPalindrome(10));      // false
        System.out.println("0 → " + sol.isPalindrome(0));         // true
    }
}
