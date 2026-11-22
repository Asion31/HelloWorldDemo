package basic.day4;

/**
 * 第4章 封装练习：getter / setter
 * 知识点：
 * 1. private 把成员变量藏起来，外部不能 student.score = 120 直接改
 * 2. 只能通过 setter 赋值、getter 取值，通道唯一可控
 * 3. setter 里能加校验，这就是"封装"的意义：数据由类自己守着
 */
public class Student {
    private String name;
    private int score;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        if(score < 0 || score > 100){
            System.out.println("分数不合法："+score);
            return;
        }
        this.score = score;
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.setName("小明");
        s.setScore(95);
        System.out.println("姓名：" + s.getName() + "，分数：" + s.getScore());

        s.setScore(120);                 // 非法值，应被拦下
        System.out.println("再次查询分数：" + s.getScore());  // 应该还是 95
    }
}
