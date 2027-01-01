package com.lab.w00;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

/**
 * S00-4 动手热身：类与对象、构造方法、private 与 getter/setter（Code-First / 实践先行）。
 *
 * <p>执行步骤：
 * 1. 先点击左侧绿色小三角运行 main，确认可以正常执行；
 * 2. TODO：编写一个简易 Product 类（可写在同一包下或作为静态内部类），包含名称、价格、库存等 private 字段；
 * 3. TODO：为 Product 提供构造方法与 getter/setter；
 * 4. TODO：在 main 中创建 2 个 Product 对象，通过 setter 修改属性并用 getter 打印出来；
 * 5. 用自己的话总结：什么是「类」，什么是「对象」。
 */
public class S00_4_ProductClassDemo {

    public static void main(String[] args) {
        System.out.println("S00-4 已就绪：创建你的第一个 Product 类和 2 个对象吧！");
        Scanner sc = new Scanner(System.in);
        List<Product> products = new ArrayList<>();     //后续内容，动态数组

        // TODO: 创建 Product 对象、调用 getter/setter 修改库存或价格并打印
        Product computer = new Product("Computer", 12999, 25);
        products.add(computer);

        Product phone = new Product();
        products.add(phone);
        phone.setName("Phone");
        phone.setPrice(7999);
        phone.setStock(200);

//        computer.stock = -1;        //java: stock 在 com.lab.w00.Product 中是 private 访问控制

        while (true) {
            showProduct(products);      //展示产品
            System.out.println("Select:");
            int choice = sc.nextInt();
            if (choice < 0 || choice > products.size()) {
//                throw new IllegalArgumentException("Please select a number between 1 and " + (products.size()));
                System.out.println("Please select a number between 1 and " + (products.size()));
                continue;
            } else if (choice == 0) {
                break;
            } else {
                while (true) {
                    Product selected = products.get(choice - 1);
                    System.out.println(selected);
                    System.out.printf("1.Restock\n2.Deduct\nSelect:\n");
                    int nextChoice = sc.nextInt();
                    if (nextChoice < 1 || nextChoice > 2) {
//                    throw new IllegalArgumentException("Please select 1 or 2");
                        System.out.println("Please select 1 or 2");
                        continue;
                    } else if (nextChoice == 1) {
                        System.out.println("Enter restock qty:");
                        int restockQty = sc.nextInt();
                        selected.restock(restockQty);
                        System.out.println("Restock done: " + selected);
                        break;
                    } else if (nextChoice == 2) {
                        System.out.println("Enter deduct qty:");
                        int deductQty = sc.nextInt();
                        selected.deduct(deductQty);
                        System.out.println("Deduct done: " + selected);
                        break;
                    }
                }
            }
        }


        //构造方法练习：
//        Person ming = new Person("小明", 12);
//        System.out.println(ming.getName());
//        System.out.println(ming.getAge());

        //方法重载练习
//        Person1 ming = new Person1();
//        Person1 hong = new Person1();
//        ming.setName("Xiao Ming");
//        // 给Person增加重载方法setName(String, String):
//        hong.setName("Xiao", "Hong");
//        System.out.println(ming.getName());
//        System.out.println(hong.getName());
    }

    public static void showProduct(List<Product> products) {
        System.out.println("Current Inventory:");
        for (int i = 0; i < products.size(); i++) {
            System.out.printf("%d. %s%n", i + 1, products.get(i));
        }
        System.out.println("0. Exit");
    }


    //静态内部类,同文件平级写多个类 ，尽量少用,容易混淆，一般新写的对象都新建java。
    static class Person {
        private String name;
        private int age;

        public Person(String name, int age) {
            this.name = name;
            this.age = age;
        }


        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }
    }

    static class Person1 {
        private String name;

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setName(String fName, String lName) {
            this.name = fName + " " + lName;
        }
    }
}
