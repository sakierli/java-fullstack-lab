package com.lab.w01;

import java.util.List;
import java.util.Objects;

/**
 * W01 环境冒烟检查工具类，后续可继续在本模块添加集合与 Stream 实验代码。
 */
public final class SmokeCheck {

    private SmokeCheck() {
    }

    public static String greeting(String week) {
        if (week == null || week.isBlank()) {
            return "Ready for Java Full-Stack Lab!";
        }
        return "Ready for " + week.trim() + "!";
    }

    public static int safeSum(List<Integer> numbers) {
        if (numbers == null || numbers.isEmpty()) {
            return 0;
        }
        return numbers.stream()
                .filter(Objects::nonNull)
                .mapToInt(Integer::intValue)
                .sum();
    }
}
