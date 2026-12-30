package com.lab.w00;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * S00-2 控制流作业单元测试：覆盖乘法表构建与猜数字判定的正常路径、边界值与非法输入异常。
 */
class S00_2_ControlFlowDemoTest {

    @Test
    void buildMultiplicationTableShouldHandleOneThreeAndNine() {
        // 边界值 n = 1
        assertEquals(" | 01 |", S00_2_ControlFlowDemo.buildMultiplicationTable(1));

        // 正常路径 n = 3
        String expected3 = String.join("\n",
                " | 01 | 02 | 03 |",
                " | 02 | 04 | 06 |",
                " | 03 | 06 | 09 |");
        assertEquals(expected3, S00_2_ControlFlowDemo.buildMultiplicationTable(3));

        // 标准边界 n = 9
        String table9 = S00_2_ControlFlowDemo.buildMultiplicationTable(9);
        String[] lines = table9.split("\n");
        assertEquals(9, lines.length);
        assertEquals(" | 01 | 02 | 03 | 04 | 05 | 06 | 07 | 08 | 09 |", lines[0]);
        assertEquals(" | 09 | 18 | 27 | 36 | 45 | 54 | 63 | 72 | 81 |", lines[8]);
    }

    @Test
    void buildMultiplicationTableShouldThrowOnInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.buildMultiplicationTable(0));
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.buildMultiplicationTable(-5));
    }

    @Test
    void checkGuessShouldHandleNormalAndBoundaryValues() {
        // 正常路径：命中、过大、过小
        assertEquals("HIT", S00_2_ControlFlowDemo.checkGuess(50, 50, 1, 7));
        assertEquals("TOO_HIGH", S00_2_ControlFlowDemo.checkGuess(50, 75, 2, 7));
        assertEquals("TOO_LOW", S00_2_ControlFlowDemo.checkGuess(50, 25, 2, 7));

        // 上下界边界值：1 与 100
        assertEquals("HIT", S00_2_ControlFlowDemo.checkGuess(1, 1, 1, 7));
        assertEquals("HIT", S00_2_ControlFlowDemo.checkGuess(100, 100, 1, 7));
        assertEquals("TOO_HIGH", S00_2_ControlFlowDemo.checkGuess(1, 100, 1, 7));
        assertEquals("TOO_LOW", S00_2_ControlFlowDemo.checkGuess(100, 1, 1, 7));
    }

    @Test
    void checkGuessShouldHandleLastAttemptHitAndOutOfAttempts() {
        // 最后一次刚好猜中应判定命中
        assertEquals("HIT", S00_2_ControlFlowDemo.checkGuess(42, 42, 7, 7));
        // 最后一次未猜中应判定次数耗尽
        assertEquals("OUT_OF_ATTEMPTS", S00_2_ControlFlowDemo.checkGuess(42, 41, 7, 7));
        assertEquals("OUT_OF_ATTEMPTS", S00_2_ControlFlowDemo.checkGuess(42, 43, 7, 7));
    }

    @Test
    void checkGuessShouldThrowOnInvalidArguments() {
        // target 越界
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.checkGuess(0, 50, 1, 7));
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.checkGuess(101, 50, 1, 7));
        // guess 越界
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.checkGuess(50, 0, 1, 7));
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.checkGuess(50, 101, 1, 7));
        // 次数参数非法
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.checkGuess(50, 50, 1, 0));
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.checkGuess(50, 50, 0, 7));
        assertThrows(IllegalArgumentException.class, () -> S00_2_ControlFlowDemo.checkGuess(50, 50, 8, 7));
    }
}
