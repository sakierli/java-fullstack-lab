package com.lab.w00;

import java.util.Scanner;

/**
 * S00-2 动手热身：if/else 与 for/while 循环（Code-First / 实践先行）。
 *
 * <p>执行步骤：
 * 1. 先点击左侧绿色小三角运行 main，确认可以正常执行；
 * 2. TODO：从「猜数字游戏」或「九九乘法表」中二选一，在下方独立写出来；
 * 3. 改 1–2 处观察现象：试着改动循环起始值或终止边界（如 < 改成 <=），对比输出变化；
 * 4. 记下 2 条关于条件分支或循环边界的要点。
 */
public class S00_2_ControlFlowDemo {

    public static void main(String[] args) {
//        printIn();
//        printOut();
//        inOutPractise();
//        ifOrder();
//        ifStringJudge();
//        switchYield();
//        mora();
//        whileSum();
//        forSum();
//        forArray();
//        forEachArray();
//        forArrayReverse();
//        forEachArraySum();
//        forCalculatePi();
        multiplicationTable();
//        guessNumber();

        //System.out.println("S00-2 已就绪：选一个「猜数字」或「九九乘法表」开练吧！");

        // TODO: 在下面使用 if/else 和 for/while 完成你的小工具


    }


    public static void printOut() {
        //输出
        System.out.print("A,");
        System.out.print("B,");
        System.out.print("C.");
        System.out.println();
        System.out.println("END");
        //格式化输出
        double d = 3.1415926;
        System.out.printf("%.2f\n", d); // 显示两位小数3.14
        System.out.printf("%.4f\n", d); // 显示4位小数3.1416
    }

    public static void printIn() {
        //输入
        Scanner scanner = new Scanner(System.in); // 创建Scanner对象
        System.out.print("Input your name: "); // 打印提示
        String name = scanner.nextLine(); // 读取一行输入并获取字符串
        System.out.print("Input your age: "); // 打印提示
        int age = scanner.nextInt(); // 读取一行输入并获取整数
        System.out.printf("Hi, %s, you are %d\n", name, age); // 格式化输出
    }

    public static void inOutPractise() {
        // 输入输出的练习：请帮小明同学设计一个程序，输入上次考试成绩和本次考试成绩，输出成绩变化百分比，保留两位小数（例如，21.75%）。
        Scanner scanner = new Scanner(System.in); // 创建Scanner对象
        System.out.print("上次成绩：");
        double scoreI = scanner.nextDouble();
        System.out.print("本次成绩：");
        double scoreII = scanner.nextDouble();
        if (scoreI == scoreII) {
            System.out.println("成绩持平（0.00%）");
        } else if (scoreI == 0) {
            System.out.println("上次成绩为 0，无法计算变化百分比");
        } else {
            double changePercent = (scoreII - scoreI) / scoreI * 100;
            if (scoreII > scoreI) {
                System.out.printf("成绩提高了%.2f%%\n", changePercent);
            } else {
                System.out.printf("成绩降低了%.2f%%\n", Math.abs(changePercent));
            }
        }
    }

    public static void ifOrder() {
        int n = 100;
        if (n >= 60) {
            System.out.println("及格了");
        } else if (n >= 90) {
            System.out.println("优秀");
        } else {
            System.out.println("挂科了");
        }
        //执行发现，n = 100时，满足条件n >= 90，但输出的不是"优秀"，而是"及格了"，原因是if语句从上到下执行时，先判断n >= 60成功后，后续else不再执行，因此，if (n >= 90)没有机会执行了。
        //正确的方式是按照判断范围从大到小依次判断\或者改写成从小到大依次判断
    }

    public static void ifStringJudge() {
        String s1 = "hello";
        String s2 = "HELLO".toLowerCase();
        System.out.println(s1);
        System.out.println(s2);
        if (s1.equals(s2)) {
            System.out.println("s1 equals s2");
        } else {
            System.out.println("s1 not equals s2");
        }
        //要判断引用类型的变量内容是否相等，必须使用equals()方法
        //注意：执行语句s1.equals(s2)时，如果变量s1为null，会报NullPointerException
        //要避免NullPointerException错误，可以利用短路运算符&&：
//        String s1 = null;
//        if (s1 != null && s1.equals("hello")) {
//            System.out.println("hello");
//        }
    }

    public static void switchYield() {
        //switch方法中的yield返回值用法：
        String fruit = "orange";
        int opt = switch (fruit) {
            case "apple" -> 1;
            case "pear", "mango" -> 2;
            default -> {
                int code = fruit.hashCode();
                yield code; // switch语句返回值
            }
        };
        System.out.println("opt = " + opt);
    }

    public static void mora() {
        //猜拳
        Scanner scanner = new Scanner(System.in); // 创建Scanner对象
        System.out.println("please choice:");
        System.out.println(" 1: Rock");
        System.out.println(" 2: Scissors");
        System.out.println(" 3: Paper");
        // 用户输入:
        int choice = scanner.nextInt();
        if (choice < 1 || choice > 3) {
            System.out.println("输入无效，请输入 1、2 或 3");
            return;
        }

        // 计算机随机数 1, 2, 3:
//        int random = 1 + (int) Math.random() * 3;
//        Math.random() 生成的是 [0.0, 1.0) 的小数；
//        强制类型转换 (int) 的优先级高于乘法 *，所以会先算 (int) Math.random()，结果永远是 0；
        int random = 1 + (int) (Math.random() * 3);
        System.out.println("电脑出了: " + random);
        // [批注] 已前置校验 choice 在 1~3 范围内，避免非法输入（如 4 对电脑 2 差值为 2）误判胜负
        switch (choice - random) {
            case 0:
                System.out.println("平手");
                break;
            case -1, 2:
                System.out.println("你赢了");
                break;
            case 1, -2:
                System.out.println("你输了");
                break;
            //    case 0 -> System.out.println("平手");
            //    case -1, 2 -> System.out.println("你赢了！");
            //    case 1, -2 -> System.out.println("你输了！");
            //新版本的写法
        }
        //以上为差值法
    }

    public static void whileSum() {
        //简单的while求和实践
        int sum = 0;
        int m = 20;
        int n = 100;
        // 使用while计算M+...+N:
        while (m <= n) {
            sum += m;
            m++;
        }
        System.out.println(sum);
    }
    //dowhile是将执行前置到了判断前，其余部分与while没有区别


    public static void forSum() {
        //经典for案例
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            sum = sum + i;
        }
        System.out.println(sum);
    }

    public static void forArray() {
        //数组的求和计算
        int[] ns = {1, 4, 9, 16, 25};
        int sum = 0;
        for (int i = 0; i < ns.length; i++) {   //数组索引是从0开始计数的，所以判断条件i不能等于ns.length，本数组没有第5个，会报错
            System.out.printf("i = %d, ns[%d] = %d \n", i, i, ns[i]);
            sum = sum + ns[i];
        }
        System.out.printf("sum = %d \n", sum);
    }

    public static void forEachArray() {
        //foreach 遍历数组的用法
        int[] ns = {1, 4, 9, 16, 25};
        for (int n : ns) {
            System.out.println(n);
        }
    }
    //和for循环相比，for each循环的变量n不再是计数器，而是直接对应到数组的每个元素。for each循环的写法也更简洁。但是，for each循环无法指定遍历顺序，也无法获取数组的索引。

    public static void forArrayReverse() {
        //给定一个数组，请用for循环倒序输出每一个元素：
        int[] ns = {1, 4, 9, 16, 25};
        // [批注] 已改为 i = ns.length - 1，避免硬编码数组长度导致越界或漏打印
        for (int i = ns.length - 1; i >= 0; i--) {
            System.out.println(ns[i]);
        }
    }

    public static void forEachArraySum() {
        //利用for each循环对数组每个元素求和：
        int[] ns = {1, 4, 9, 16, 25};
        int sum = 0;
        for (int n : ns) {
            sum = sum + n;
        }
        System.out.println(sum); // 55
    }

    public static void forCalculatePi() {
        //用for计算圆周率
        double pi = 0;
        double sign = 1.0;
        for (int i = 1; i < 1000000000; i += 2) {       //中间1000000000用于控制循环次数，按照圆周率计算公式，越往后计算越精确，也就是说循环次数越多计算得出的圆周率越精确
            pi += sign / i;
            sign = -sign;      //顺序依次翻转符号
        }
        pi = pi * 4;
        System.out.println(pi);
    }

//关于break和continue：
//break语句可以跳出当前循环；
//break语句通常配合if，在满足条件时提前结束整个循环；
//break语句总是跳出最近的一层循环；
//continue语句可以提前结束本次循环；
//continue语句通常配合if，在满足条件时提前结束本次循环。


    // Gemini作业：九九乘法表
    // [批注] 单层 for 里手动重置循环变量（x = 0）虽然能跑通，但在复杂逻辑中可读性较差、容易漏写退出条件导致死循环；
    //        为满足单测验收，已抽出可测试纯方法 buildMultiplicationTable(int n)，下方保留原单层循环版本作对照。
    public static void multiplicationTable() {
        // --- 原单层循环版（保留参考） ---
        // int x = 1;
        // int y = 1;
        // for (; x <= 9; x++) {
        //     if (y == 10) {
        //         break;
        //     }
        //     int result = x * y;     // 命名习惯：一般结果取 result 不用 sum
        //     System.out.printf(" | %02d", result);  // 占位符用法 %02d 为固定占 2 位左边自动补齐 0
        //     if (x == 9) {
        //         x = 0;
        //         y++;
        //         System.out.println(" |");
        //     } /*else if (y == 10) {
        //         break;
        //     }*/ // 这样的写法不对，尾部会多一行 10，是因为 for 循环会顺序执行的原因，会先打印 10 然后再 break，应该在打印前判断并 break
        // }

        System.out.println(buildMultiplicationTable(9));
    }

    /**
     * 构建 n × n 乘法表格式化字符串（可测试纯方法）。
     *
     * @param n 乘法表维度，必须大于 0
     * @return 格式化后的乘法表字符串
     * @throws IllegalArgumentException 当 n <= 0 时抛出
     */
    public static String buildMultiplicationTable(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n 必须大于 0，当前值: " + n);
        }
        StringBuilder sb = new StringBuilder();
        for (int y = 1; y <= n; y++) {
            for (int x = 1; x <= n; x++) {
                sb.append(String.format(" | %02d", x * y));
            }
            sb.append(" |");
            if (y < n) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    // Gemini作业：猜数字游戏
    // [批注] 本轮复查已修复的关键问题：
    //   1. 越界判断 (guess > 100 || guess < 1) 已移到最前面的 if，避免被 guess > target / guess < target 截走成为死代码；
    //   2. 已删掉“大了”分支多余的 continue，保证大小两种情况都会统一打印“再试试：”；
    //   3. 无限循环改为 while (true) 更直观，并补充了猜题次数 count 统计。
    // [批注] 为满足单测验收，已抽出可测试判定方法 checkGuess(target, guess, attempt, maxAttempts)，下方保留原分支逻辑作对照。
    public static void guessNumber() {
        int target = 1 + (int) (Math.random() * 100);
        int maxAttempts = 7;
        Scanner scanner = new Scanner(System.in);
        System.out.print("猜一个数字吧（1~100，最多 " + maxAttempts + " 次）：");
        int count = 1;
        while (true) {
            int guess = scanner.nextInt();
            // --- 原控制台判定逻辑（保留参考） ---
            // if (guess > 100 || guess < 1) { // [批注] 优先拦截非法越界输入，利用 if/else if 互斥跳过后面的大小判断
            //     System.out.printf("第%d次，", count);
            //     System.out.println("要输入一个1-100的数字");
            // } else if (guess > target) {
            //     System.out.printf("第%d次，", count);
            //     System.out.println("可惜，大了");
            // } else if (guess < target) {
            //     System.out.printf("第%d次，", count);
            //     System.out.println("可惜，小了");
            // } else if (guess == target) {
            //     System.out.printf("第%d次，", count);
            //     System.out.println("猜对了！");
            //     break;
            // }
            // System.out.printf("再试试：");
            // count++;

            try {
                String verdict = checkGuess(target, guess, count, maxAttempts);
                System.out.printf("第%d次，", count);
                switch (verdict) {
                    case "HIT" -> {
                        System.out.println("猜对了！");
                        return;
                    }
                    case "OUT_OF_ATTEMPTS" -> {
                        System.out.println("机会用完了，正确答案是 " + target);
                        return;
                    }
                    case "TOO_HIGH" -> System.out.println("可惜，大了");
                    case "TOO_LOW" -> System.out.println("可惜，小了");
                }
                count++;
            } catch (IllegalArgumentException e) {
                System.out.println("输入非法：" + e.getMessage());
            }
            System.out.print("再试试：");
        }
    }

    /**
     * 猜数字单轮判定方法（可测试纯方法，含次数与非法参数校验）。
     *
     * @param target      目标答案，范围 1~100
     * @param guess       玩家猜测，范围 1~100
     * @param attempt     当前第几次猜测，范围 1~maxAttempts
     * @param maxAttempts 最大允许次数，必须大于 0
     * @return "HIT" | "TOO_HIGH" | "TOO_LOW" | "OUT_OF_ATTEMPTS"
     * @throws IllegalArgumentException 当任意参数越界或非法时抛出
     */
    public static String checkGuess(int target, int guess, int attempt, int maxAttempts) {
        if (target < 1 || target > 100) {
            throw new IllegalArgumentException("target 必须在 1~100 之间，当前值: " + target);
        }
        if (guess < 1 || guess > 100) {
            throw new IllegalArgumentException("guess 必须在 1~100 之间，当前值: " + guess);
        }
        if (maxAttempts <= 0 || attempt <= 0 || attempt > maxAttempts) {
            throw new IllegalArgumentException(
                    "次数参数非法: attempt=" + attempt + ", maxAttempts=" + maxAttempts);
        }
        // 先判命中，再判次数耗尽：保证最后一次刚好猜中时算赢而不是耗尽
        if (guess == target) {
            return "HIT";
        }
        if (attempt == maxAttempts) {
            return "OUT_OF_ATTEMPTS";
        }
        if (guess > target) {
            return "TOO_HIGH";
        }
        return "TOO_LOW";
    }
}
