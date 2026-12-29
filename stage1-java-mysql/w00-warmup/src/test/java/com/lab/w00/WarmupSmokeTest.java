package com.lab.w00;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * W00 热身模块冒烟测试：确认 Maven + JUnit 5 环境就绪。
 */
class WarmupSmokeTest {

    @Test
    void warmupModuleIsReady() {
        assertEquals(2, 1 + 1);
    }

    @Test
    void divisionAndZeroRulesWorkAsExpected() {
        assertEquals(2, 5 / 2);
        assertEquals(2.5, 5.0 / 2, 1e-6);
        assertThrows(ArithmeticException.class, () -> {
            int ignored = 1 / 0;
        });
        assertTrue(Double.isInfinite(1.0 / 0));
        assertTrue(Double.isNaN(0.0 / 0));
    }
}