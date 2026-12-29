package com.lab.w01.s01;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * S01 动手实验：自定义字段注解。
 *
 * <p>思考题：为什么这里必须声明 {@link RetentionPolicy#RUNTIME}？
 * 如果改成 CLASS 或 SOURCE，反射还能读取到该注解吗？
 *
 * <p>TODO: 按需扩展注解属性，例如：
 * - String label() default "";   // 字段显示名称
 * - boolean masked() default false; // 是否在日志输出时脱敏（如手机号、令牌）
 */
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface LogField {
}
