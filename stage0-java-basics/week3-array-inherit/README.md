# 阶段0 / Week3：第5章 游戏综合实战 + 第6章 API/ArrayList + 第7章 继承/多态
> 本周任务共 6 天，第 6 天复盘不上新内容。
- [x] **Day 1**：第5章（后半）：SimpleStartup 游戏类与测试代码（主循环、键盘输入辅助类延后）+ LeetCode 1 题
- [x] **Day 2**：第6章（前半）：常用 API（String、Math）、ArrayList 入门 + LeetCode 2 题
- [ ] **Day 3**：第6章（后半）：ArrayList 增删改查 + 一个通讯录小练习 + LeetCode 1~2题
- [ ] **Day 4**：第7章（前半）：继承、extends、super、方法重写 + LeetCode 1~2题
- [ ] **Day 5**：第7章（后半）：多态、动态绑定、向上转型 + LeetCode 1~2题
- [ ] **Day 6**：本周复盘 + LeetCode 1~2题 + 画一次继承关系图

## 代码索引

| 学习日 | Java 主线 | 算法 |
|---|---|---|
| Day1 | `basic/day1/SimpleStartup.java` | `algorithm/day1/IsPalindrome.java` |
| Day2 | `basic/day2/StringDemo.java`、`MathDemo.java`、`ArrayListDemo.java`、`RandomListDemo.java` | `algorithm/day2/RomanToInt.java`、`LongestCommonPrefix.java` |

## Day2 知识点小结

- **String**：`length()` / `charAt(i)` / `substring(a,b)` 左闭右开 / `indexOf` 找不到返回 -1 / 内容比较必须用 `equals` 不用 `==` / 不可变，`toUpperCase` 等返回新串
- **Math**：全部 static，类名直接调；`pow`、`sqrt` 返回 double，`round` 返回 long；随机整数公式 `(int)(Math.random()*范围)+起始值`
- **ArrayList**：`add / get / set / remove / size / contains`；长度是 `size()` 不是 `length()`；泛型只能写包装类（`Integer` 而非 `int`）；`remove(下标)` 与 `remove(对象)` 是重载
- **踩坑**：求和变量必须声明在循环外，否则每轮被重置

## 本周复盘（第 6 天）
- [ ] LeetCode 1~2题
- [ ] 画一次继承关系图
- [ ] 把本周代码 commit，message：`【stage0/week3】第5章 游戏综合实战 + 第6章 String/ArrayList + 第7章 继承/多态`
