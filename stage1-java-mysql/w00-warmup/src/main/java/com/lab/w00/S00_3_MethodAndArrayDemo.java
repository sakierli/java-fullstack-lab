package com.lab.w00;

import java.util.Scanner;
import java.util.Arrays;

/**
 * S00-3 动手热身：方法（参数/返回值）与数组（Code-First / 实践先行）。
 *
 * <p>执行步骤：
 * 1. 先点击左侧绿色小三角运行 main，确认可以正常执行；
 * 2. 在类里拆出 2 个独立方法：
 * - 求 int 数组最大值的方法；
 * - 求 int 数组平均值的方法；
 * 3. 在 main 中准备 2–3 组不同数组（如含负数、单元素）分别调用并打印结果；
 * 4. 改 1 处观察现象：试着传入空数组，看看会发生什么并思考怎么保护。
 */
public class S00_3_MethodAndArrayDemo {

    // 在下方准备测试数组，并调用你拆出的方法
    public static int[] arrNormal = {1, 2, 3, 4, 5, 5};
    public static int[] arrNegative = {-1, -2, -3, -4, -5, -5};
    public static int[] arrSingle = {15};
    public static int[] arrEmpty = {};
    public static int[] arrNull = null;

    public static void main(String[] args) {
//        System.out.println("S00-3 已就绪：尝试拆分最大值与平均值两个方法并测试吧！");
//        forEachArray();
//        printArray();
//        reverseOrderArray();
//        sortArray();
//        objectPractise();
//        objectPractise2();
//        methodPractise();


        for (; ; ) {
            System.out.println("请选择测试功能：");
            System.out.printf("1.求最大值\n2.求平均值\n");
            int choice1 = getScanner();
            if (choice1 != 1 && choice1 != 2) {
                System.out.println("请输入1或2！");
            } else if (choice1 == 1) {
                printArr();
                int choice2 = getScanner();
                if (choice2 < 1 || choice2 > 5) {
                    System.out.println("请输入1~5从列表中选择一组数组！");
                } else if (choice2 == 1) {
                    System.out.println("最大值为：" + max(arrNormal));
                    break;
                } else if (choice2 == 2) {
                    System.out.println("最大值为：" + max(arrNegative));
                    break;
                } else if (choice2 == 3) {
                    System.out.println("最大值为：" + max(arrSingle));
                    break;
                } else if (choice2 == 4) {
                    System.out.println("最大值为：" + max(arrEmpty));
                    break;
                } else if (choice2 == 5) {
                    System.out.println("最大值为：" + max(arrNull));
                    break;
                }
            } else if (choice1 == 2) {
                printArr();
                int choice2 = getScanner();
                if (choice2 < 1 || choice2 > 5) {
                    System.out.println("请输入1~5从列表中选择一组数组！");
                } else if (choice2 == 1) {
                    System.out.println("平均值为：" + average(arrNormal));
                    break;
                } else if (choice2 == 2) {
                    System.out.println("平均值为：" + average(arrNegative));
                    break;
                } else if (choice2 == 3) {
                    System.out.println("平均值为：" + average(arrSingle));
                    break;
                } else if (choice2 == 4) {
                    System.out.println("平均值为：" + average(arrEmpty));
                    break;
                } else if (choice2 == 5) {
                    System.out.println("平均值为：" + average(arrNull));
                    break;
                }
            }
        }


//        System.out.println(max(arrNormal));
    }

    public static int getScanner() {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();
        return choice;
    }

    public static void printArr() {
        System.out.printf("请选择数组：\n当前数组：\n");
        System.out.printf("1.arrNormal = %s\n2.arrNegative = %s\n3.arrSingle = %s\n4.arrEmpty = %s\n5.arrNull = %s\n", Arrays.toString(arrNormal), Arrays.toString(arrNegative), Arrays.toString(arrSingle), Arrays.toString(arrEmpty), Arrays.toString(arrNull));
    }

    // 在这里定义求最大值的方法

    public static int max(int[] nums) {

        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("can't be null or empty");
        }
        int maxnum = nums[0];
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > maxnum) {
                maxnum = nums[i];
            }

        }

        return maxnum;
    }
    // 在这里定义求平均值的方法

    public static double average(int[] nums) {
        if (nums == null || nums.length == 0) {
            throw new IllegalArgumentException("can't be null or empty");
        }
        long sumnum = 0;
        for (int i = 0; i < nums.length; i++) {
            sumnum += nums[i];
        }
        return (double) sumnum / nums.length;
    }


    //以下为学习中的练习
    public static void forEachArray() {
        //注意：在for (int n : ns)循环中，变量n直接拿到ns数组的元素，而不是索引。
        //显然for each循环更加简洁。但是，for each循环无法拿到数组的索引，因此，到底用哪一种for循环，取决于我们的需要。
        int[] ns = {1, 4, 9, 16, 25};
        for (int n : ns) {
            System.out.println(n);
        }
    }

    public static void printArray() {
        //Java标准库提供了Arrays.toString()，可以快速打印数组内容：
        int[] ns = {1, 1, 2, 3, 5, 8};
        System.out.println(Arrays.toString(ns));
    }

    public static void reverseOrderArray() {
        int[] ns = {1, 4, 9, 16, 25};
        // 倒序打印数组元素:
        for (int i = ns.length - 1; i >= 0; i--) {
            int n = ns[i];
            System.out.println(n);
        }
    }

    public static void sortArray() {
        int[] ns = {28, 12, 89, 73, 65, 18, 96, 50, 8, 36};
        Arrays.sort(ns);
        // 排序前:
        System.out.println(Arrays.toString(ns));
        // 排序后:
//        int[] nstemp = ns;
//        for(int i = nstemp.length - 1 , j = 0  ; i >= 0; i-- , j++) {
//            int n = nstemp[i];
//            ns[j] = n ;
//        }  **需要特别注意int[] nstemp = ns; 并没有复制出一份新数组，只是让 nstemp 和 ns 指向了内存中同一个数组。所以循环跑到一半时，你往 ns[j] 写入新值，同时把 nstemp 前半段原本的数据也覆盖掉了
        for (int i = ns.length - 1, j = 0; j < i; i--, j++) {
            int tmp = ns[j];
            ns[j] = ns[i];  //指针对齐
            ns[i] = tmp;    //更换原指针
        }
        System.out.println(Arrays.toString(ns));
        if (Arrays.toString(ns).equals("[96, 89, 73, 65, 50, 36, 28, 18, 12, 8]")) {
            System.out.println("测试成功");
        } else {
            System.out.println("测试失败");
        }
    }

    //二维及高维数组与数组类似，大致了解了，应用场景也非常少


    public static void objectPractise() {
        //关于“面向对象”
        City bj = new City();
        bj.name = "Beijing";
        bj.latitude = 39.903;
        bj.longitude = 116.401;
        System.out.println(bj.name);
        System.out.println("location: " + bj.latitude + ", " + bj.longitude);
    }

    public static void objectPractise2() {
        Person ming = new Person();
//        ming.name = "Xiao Ming"; // 对字段name赋值
//        ming.age = 12; // 对字段age赋值
        //对private直接赋值会报错
        //java: name 在 com.lab.w00.Person 中是 private 访问控制
    }

    public static void methodPractise() {
        Person ming = new Person();
        ming.setName("Xiao Ming"); // 设置name
        ming.setAge(12); // 设置age
        System.out.println(ming.getName() + ", " + ming.getAge());

        Person hong = new Person();     //方法可以多次调用创建不同的实例
        hong.setName("Xiao Hong");
        hong.setAge(23);
        System.out.println(hong.getName() + ", " + hong.getAge());
    }

}


class City {
    public String name;
    public double latitude;
    public double longitude;
}

class Person {
    private String name;
    private int age;

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {       //判断入参
            throw new IllegalArgumentException("invalid name");     //抛出异常
        }
        this.name = name.strip();
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        if (age < 0 || age > 100) {
            throw new IllegalArgumentException("invalid age value");
        }
        this.age = age;
    }
}
