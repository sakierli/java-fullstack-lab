package com.lab.w01.s01;

import java.util.Map;

/**
 * S01 动手实验：通过反射读取标记了 {@link LogField} 的字段值。
 */
public final class FieldLoggerDemo {

    private FieldLoggerDemo() {
    }

    /**
     * 提取目标对象中所有标记了 {@link LogField} 的字段名与字段值。
     *
     * <p>TODO 实现步骤提示：
     * 1. 处理 target 为 null 的边界情况（返回空 Map 或抛出 IllegalArgumentException，并在测试中明确约定）；
     * 2. 使用 LinkedHashMap 保持字段读取顺序；
     * 3. 通过 target.getClass().getDeclaredFields() 遍历所有声明字段；
     * 4. 判断 field.isAnnotationPresent(LogField.class)；
     * 5. 调用 field.setAccessible(true) 以访问 private 字段；
     * 6. 调用 field.get(target) 读取值，合理处理 IllegalAccessException；
     * 7. 进阶：如果给 @LogField 加了 label()/masked() 属性，可在这里按注解属性格式化输出。
     */
    public static Map<String, Object> extractLoggedFields(Object target) {
        throw new UnsupportedOperationException("TODO: 完成 S01 反射读取 @LogField 字段实现");
    }
}
