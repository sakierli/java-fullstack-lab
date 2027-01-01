package com.lab.w00;

/**
 * S00-4 作业：Product 商品类（类与对象、构造方法、封装与校验）。
 *
 * <p>
 * 1. 定义 private 字段：name、price、stock；
 * 2. 编写构造方法与 getter/setter，手敲校验并抛出 IllegalArgumentException（拦住 name 为 null/空白、price < 0、stock < 0）；
 * 3. 编写 restock(int qty) 与 deduct(int qty)（deduct 拦住 qty <= 0 和超扣，抛异常且原库存不变）；
 * 4. 重写 toString()。
 */
public class Product {

    public Product() {
    }

    //定义 private 字段 name、price、stock
    private String name;
    private double price;
    private int stock;

    // 编写构造方法（含参数校验）
    public Product(String name, double price, int stock) {
        //if判断入参
//        if (name == null || price < 0 || stock < 0) {
//            throw new IllegalArgumentException("Check input parameters:name can't be null, price and stock number can't be less than 0");
//        } else {
//            this.name = name;
//            this.price = price;
//            this.stock = stock;
//        }

        //或者直接调用方法（前提是方法内已校验）：
        setStock(stock);
        setName(name);
        setPrice(price);
    }

    //编写 getter / setter（setter 含参数校验）
//    public String getter(String txt) {
//        if (txt == null){
//            throw new NullPointerException("can't be null");
//        }
//        else if (txt.equalsIgnoreCase("name")) {
//            txt = this.name;
//        } else if (txt.equalsIgnoreCase("price")) {
//            return this.price + "";
//        } else if (txt.equalsIgnoreCase("stock")) {
//            txt = this.stock + "";
//        }else  {
//            throw new NullPointerException("Invalid input");
//        }
//        return txt;
//    }     //这是不规范的写法，错误理解了需求，下面重写getter:
    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name can't be null or empty");
        } else {
            this.name = name;
        }
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("price can't be negative");
        } else {
            this.price = price;
        }
    }

    public void setStock(int stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("stock can't be negative");
        } else {
            this.stock = stock;
        }
    }

    //编写 restock(int qty) 与 deduct(int qty)
    public int restock(int qty) {       //补货
        if (qty <= 0) {
            throw new IllegalArgumentException("qty can't be zero or negative");
        } else {
            return this.stock += qty;
        }
    }

    public int deduct(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("qty can't be zero or negative");
        } else if (qty > this.stock) {
            throw new IllegalArgumentException("qty can't exceed stock");
        } else {
            return this.stock -= qty;
        }
    }

    //重写 toString()
    @Override
    public String toString() {
        return "Product [name=" + this.name + ", price=" + this.price + ", stock=" + this.stock + "]";
    }
}
