package com.lab.w00;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * S00-4 类与对象、封装作业单元测试：
 * 覆盖正常创建与读写、对象隔离、非法参数校验、恰好扣至 0 以及超扣后原库存不变。
 */
class ProductTest {

    private static final double EPS = 1e-9;

    @Test
    void shouldCreateReadUpdateAndFormatProduct() {
        // 正常三参创建与 getter 读取
        Product computer = new Product("Computer", 12999.0, 25);
        assertEquals("Computer", computer.getName());
        assertEquals(12999.0, computer.getPrice(), EPS);
        assertEquals(25, computer.getStock());
        assertEquals("Product [name=Computer, price=12999.0, stock=25]", computer.toString());

        // 合法 0 边界（免费商品 / 0 库存）
        Product freeSample = new Product("Sample", 0.0, 0);
        assertEquals(0.0, freeSample.getPrice(), EPS);
        assertEquals(0, freeSample.getStock());

        // setter 修改与 restock / deduct 正常增减
        computer.setName("Laptop");
        computer.setPrice(9999.5);
        computer.setStock(10);
        assertEquals("Laptop", computer.getName());
        assertEquals(9999.5, computer.getPrice(), EPS);
        assertEquals(10, computer.getStock());

        assertEquals(15, computer.restock(5));
        assertEquals(15, computer.getStock());
        assertEquals(12, computer.deduct(3));
        assertEquals(12, computer.getStock());
    }

    @Test
    void shouldIsolateDifferentProductInstances() {
        Product productA = new Product("Computer", 12999.0, 25);
        Product productB = new Product("Phone", 7999.0, 200);

        // 修改 productA 的所有属性并操作库存
        productA.setName("Gaming PC");
        productA.setPrice(15999.0);
        productA.setStock(10);
        productA.restock(5);
        productA.deduct(3);

        // productA 已更新
        assertEquals("Gaming PC", productA.getName());
        assertEquals(15999.0, productA.getPrice(), EPS);
        assertEquals(12, productA.getStock());

        // productB 必须完全不受影响
        assertEquals("Phone", productB.getName());
        assertEquals(7999.0, productB.getPrice(), EPS);
        assertEquals(200, productB.getStock());
    }

    @Test
    void constructorShouldThrowOnInvalidArguments() {
        // name 为 null、空字符串或纯空白
        assertThrows(IllegalArgumentException.class, () -> new Product(null, 100.0, 10));
        assertThrows(IllegalArgumentException.class, () -> new Product("", 100.0, 10));
        assertThrows(IllegalArgumentException.class, () -> new Product("   ", 100.0, 10));

        // price < 0 或 stock < 0
        assertThrows(IllegalArgumentException.class, () -> new Product("Mouse", -0.01, 10));
        assertThrows(IllegalArgumentException.class, () -> new Product("Mouse", 100.0, -1));
    }

    @Test
    void settersShouldThrowOnInvalidArgumentsWithoutMutatingState() {
        Product product = new Product("Keyboard", 299.0, 15);

        assertThrows(IllegalArgumentException.class, () -> product.setName(null));
        assertThrows(IllegalArgumentException.class, () -> product.setName(""));
        assertThrows(IllegalArgumentException.class, () -> product.setName(" \t "));
        assertThrows(IllegalArgumentException.class, () -> product.setPrice(-1.0));
        assertThrows(IllegalArgumentException.class, () -> product.setStock(-5));

        // 抛异常后原有字段值保持不变
        assertEquals("Keyboard", product.getName());
        assertEquals(299.0, product.getPrice(), EPS);
        assertEquals(15, product.getStock());
    }

    @Test
    void restockAndDeductShouldThrowOnNonPositiveQtyWithoutMutatingStock() {
        Product product = new Product("Monitor", 1999.0, 8);

        assertThrows(IllegalArgumentException.class, () -> product.restock(0));
        assertThrows(IllegalArgumentException.class, () -> product.restock(-2));
        assertThrows(IllegalArgumentException.class, () -> product.deduct(0));
        assertThrows(IllegalArgumentException.class, () -> product.deduct(-3));

        // 非法增减后原库存不变
        assertEquals(8, product.getStock());
    }

    @Test
    void deductShouldAllowExactZeroAndKeepStockUnchangedOnOverDeduct() {
        // 恰好扣至 0 应正常成功
        Product product = new Product("Mouse", 99.0, 10);
        assertEquals(6, product.deduct(4));
        assertEquals(0, product.deduct(6));
        assertEquals(0, product.getStock());

        // 库存为 0 时继续扣减应抛异常，库存保持 0
        assertThrows(IllegalArgumentException.class, () -> product.deduct(1));
        assertEquals(0, product.getStock());

        // 超扣（库存 5 扣 6）应抛异常，且原库存保持 5 不变
        product.restock(5);
        assertThrows(IllegalArgumentException.class, () -> product.deduct(6));
        assertEquals(5, product.getStock());
    }
}
