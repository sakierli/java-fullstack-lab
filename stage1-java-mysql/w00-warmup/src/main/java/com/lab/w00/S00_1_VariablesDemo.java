package com.lab.w00;

/**
 * S00-1 动手热身：Hello World、变量、基本数据类型与运算符（Code-First / 实践先行）。
 *
 * <p>执行步骤：
 * 1. 先直接点击左侧绿色小三角运行 main，确认控制台输出正常；
 * 2. TODO：定义姓名（String）、年龄（int）、身高（double）等变量并打印个人信息；
 * 3. TODO：做 2–3 个简单算术运算并打印结果；
 * 4. 改 1–2 处观察现象：比如把整数相除改成浮点数相除，或故意写一个除零操作观察报错信息；
 * 5. 在 notes/W00/S00-1-hello-variables-operators.md 记下 2–3 条自己能说清的要点。
 */
public class S00_1_VariablesDemo {

    public static void main(String[] args) {
        String name = "Saki";
        int age = 30;
        double height  = 183.4;

        System.out.println("name = " + name + "\n" + "age = " + age + "\n" + "height  = " + height );

        // 整数运算：
        int n = 100;
        // sum = 1 + 2 + ... + n
        int sum = ((n + 1) * n) / 2;
        System.out.println(sum);
        System.out.println(sum == 5050 ? "整数运算测试通过" : "整数运算测试失败");

        // 浮点运算：
        double a = 1.0;
        double b = 3.0;
        double c = -4.0;
        // 求平方根可用 Math.sqrt():
        // System.out.println(Math.sqrt(2)); ==> 1.414
        double r1 = (-b + Math.sqrt(b * b - 4 * a * c)) / (2 * a); // Java 没有幂运算符，b^2 这种方式不对
        double r2 = (-b - Math.sqrt(b * b - 4 * a * c)) / (2 * a);
        System.out.println(r1);
        System.out.println(r2);
        // 浮点数比较避免直接使用 ==，改用差值小于极小误差（1e-6）判断精度
        boolean rootOk = Math.abs(r1 - 1.0) < 1e-6 && Math.abs(r2 - (-4.0)) < 1e-6;
        System.out.println(rootOk ? "浮点运算测试通过" : "浮点运算测试失败");

        // 布尔运算：
        int age1 = 7;
        // primary student 的定义：6~12 岁
        boolean isPrimaryStudent = age1 >= 6 && age1 <= 12;
        System.out.println(isPrimaryStudent ? "Yes" : "No");

        // 字符串运算：
        // 请将下面一组 int 值视为字符的 Unicode 码，把它们拼成一个字符串：
        int a1 = 72;
        int b1 = 105;
        int c1 = 65281;
        String s = "" + (char) a1 + (char) b1 + (char) c1; // 强转 char 后拼接，前面补 "" 避免被数值提升为 int
        System.out.println(s);

        System.out.println("5 / 2 = " + (5 / 2));
        System.out.println("5.0 / 2 = " + (5.0 / 2));
        System.out.println("1.0 / 0 = " + (1.0 / 0));
        System.out.println("0.0 / 0 = " + (0.0 / 0));
        try {
            int x = 1 / 0;
            System.out.println(x);
        } catch (ArithmeticException e) {
            System.out.println("1 / 0 抛出运行时异常: " + e.getMessage());
        }
    }
}
