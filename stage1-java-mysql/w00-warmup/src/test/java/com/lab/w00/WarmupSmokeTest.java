package com.lab.w00;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * W00 热身模块冒烟测试：确认 Maven + JUnit 5 环境就绪。
 */
class WarmupSmokeTest {

    @Test
    void warmupModuleIsReady() {
        assertEquals(2, 1 + 1);
    }
}
