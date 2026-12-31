package com.lab.w00;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * S00-3 方法与数组作业单元测试：覆盖最大值、平均值（含防 int 溢出）、引用传递实验与非法输入异常。
 */
class S00_3_MethodAndArrayDemoTest {

    private static final double EPS = 1e-9;

    @Test
    void maxShouldHandleNormalNegativeSingleAndDuplicateArrays() {
        // 正常路径（含重复值）
        assertEquals(5, S00_3_MethodAndArrayDemo.max(new int[]{1, 2, 3, 4, 5, 5}));
        // 全负数（含重复值），验证初始值不是 0
        assertEquals(-1, S00_3_MethodAndArrayDemo.max(new int[]{-1, -2, -3, -4, -5, -5}));
        // 单元素边界（正数 / 负数）
        assertEquals(15, S00_3_MethodAndArrayDemo.max(new int[]{15}));
        assertEquals(-7, S00_3_MethodAndArrayDemo.max(new int[]{-7}));
        // 最大值在中间
        assertEquals(99, S00_3_MethodAndArrayDemo.max(new int[]{3, 99, 12}));
        // int 极值边界
        assertEquals(Integer.MIN_VALUE, S00_3_MethodAndArrayDemo.max(new int[]{Integer.MIN_VALUE}));
        assertEquals(Integer.MAX_VALUE, S00_3_MethodAndArrayDemo.max(new int[]{Integer.MIN_VALUE, 0, Integer.MAX_VALUE}));
    }

    @Test
    void maxShouldThrowOnNullOrEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> S00_3_MethodAndArrayDemo.max(null));
        assertThrows(IllegalArgumentException.class, () -> S00_3_MethodAndArrayDemo.max(new int[]{}));
    }

    @Test
    void averageShouldHandleNormalNegativeSingleAndFractionalValues() {
        // 正常路径（含重复值与除不尽小数）
        assertEquals(20.0 / 6, S00_3_MethodAndArrayDemo.average(new int[]{1, 2, 3, 4, 5, 5}), EPS);
        // 捕获 long / int 整数截断问题（正确值 1.5，截断会变成 1.0）
        assertEquals(1.5, S00_3_MethodAndArrayDemo.average(new int[]{1, 2}), EPS);
        // 全负数（含重复值）
        assertEquals(-20.0 / 6, S00_3_MethodAndArrayDemo.average(new int[]{-1, -2, -3, -4, -5, -5}), EPS);
        // 单元素边界
        assertEquals(15.0, S00_3_MethodAndArrayDemo.average(new int[]{15}), EPS);
        assertEquals(-7.0, S00_3_MethodAndArrayDemo.average(new int[]{-7}), EPS);
    }

    @Test
    void averageShouldPreventIntOverflowWithLongSum() {
        // 若 sum 用 int 累加，两个 Integer.MAX_VALUE 相加会溢出变成 -2，平均值变成 -1.0
        assertEquals(
                (double) Integer.MAX_VALUE,
                S00_3_MethodAndArrayDemo.average(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE}),
                EPS
        );
        assertEquals(
                (double) Integer.MAX_VALUE,
                S00_3_MethodAndArrayDemo.average(new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE}),
                EPS
        );
        // 负极值同样不应溢出
        assertEquals(
                (double) Integer.MIN_VALUE,
                S00_3_MethodAndArrayDemo.average(new int[]{Integer.MIN_VALUE, Integer.MIN_VALUE}),
                EPS
        );
    }

    @Test
    void averageShouldThrowOnNullOrEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> S00_3_MethodAndArrayDemo.average(null));
        assertThrows(IllegalArgumentException.class, () -> S00_3_MethodAndArrayDemo.average(new int[]{}));
    }

    @Test
    void maxAndAverageShouldNotMutateCallerArrayAndReferenceMutationShouldAffectCaller() {
        int[] nums = {3, 1, 4, 1, 5};
        assertEquals(5, S00_3_MethodAndArrayDemo.max(nums));
        assertEquals(2.8, S00_3_MethodAndArrayDemo.average(nums), EPS);
        // 调用纯方法不应修改调用方数组
        assertArrayEquals(new int[]{3, 1, 4, 1, 5}, nums);

        // 引用传递实验：给形参变量本身重新赋值，不影响调用方原引用
        reassignParameter(nums);
        assertArrayEquals(new int[]{3, 1, 4, 1, 5}, nums);

        // 引用传递实验：通过形参修改数组内部元素，会影响调用方原数组
        mutateFirstElement(nums);
        assertArrayEquals(new int[]{999, 1, 4, 1, 5}, nums);
    }

    private static void mutateFirstElement(int[] nums) {
        nums[0] = 999;
    }

    private static void reassignParameter(int[] nums) {
        nums = new int[]{0, 0, 0};
    }
}
