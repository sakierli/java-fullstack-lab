# S00-1 学习笔记 · Hello World、变量、基本数据类型与运算符

## 1. 单元元数据

- **单元编号**：`S00-1`（所属周次：`W00`，阶段：热身（前置））
- **日期（CST / UTC+8）**：`2026-12-29`
- **实际档位**：M（90–120m 标准）
- **签到时间 / 签退时间**：`2026-12-29 15:40 CST` → `2026-12-29 18:10 CST`
- **关联代码 / Git Commit**：`43debf5`（初始提交）、`2367291`（补齐除零实验、单测与笔记，`main`）
- **当日状态**：`DONE`

## 2. 跑通后的要点总结（2～3 条大白话，严禁抄书）

1. `int` 是 4 字节整数，`double` 是 8 字节浮点数，`String`（注意首字母大写）是长度可变的引用数据类型，不是固定 4/8 字节。
2. 整数除零（如 `1 / 0`）编译能通过，但跑起来会抛运行时异常 `ArithmeticException`；浮点数除零不会报错，而是得到特殊值（如 `1.0 / 0` 得到 `Infinity`，`0.0 / 0` 得到 `NaN`）。
3. Java 没有幂运算符，`^` 其实是按位异或，求平方不能写 `b^2`，要用 `b * b` 或 `Math.pow(b, 2)`。

## 3. 动手编码 / 实验记录

- **实验路径 / 类名**：
  - `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_1_VariablesDemo.java`
  - `stage1-java-mysql/w00-warmup/src/test/java/com/lab/w00/WarmupSmokeTest.java`
- **完成了哪些实验**：
  - 定义 `String`、`int`、`double`（`height`）变量并打印个人信息；
  - 等差数列求和（`1 + 2 + ... + 100 = 5050`）与一元二次方程求根（浮点运算与 `Math.sqrt`）；
  - 小学生年龄区间布尔判断（`6~12` 岁）与 Unicode 码转 `char` 拼接 `"Hi！"`；
  - 整数截断除 vs 浮点除对比（`5 / 2 = 2` vs `5.0 / 2 = 2.5`）；
  - 除零实验：`try/catch` 捕获 `1 / 0` 抛出的 `ArithmeticException`，实测 `1.0 / 0 = Infinity`、`0.0 / 0 = NaN`；
  - 在 `WarmupSmokeTest` 中补充 JUnit 5 断言（`assertEquals`、`assertThrows`、`Double.isInfinite`、`Double.isNaN`）并跑通。
- **遇到的报错、小坑与解决方式**：
  - 求平方时下意识写成 `b^2`，Java 中没有幂运算符，改用 `b * b`（或 `Math.pow(b, 2)`）解决；
  - `char + char` 会被数值提升为 `int` 相加，在算式最前面补 `""` 才能按字符串拼接；
  - 复查时修正了小学生判断边界（`age1 <= 17` → `<= 12`）、变量命名（`high` → `height`）以及浮点比较精度写法（`Math.abs(...) < 1e-6`）；
  - 首次写 JUnit 单测时把新 `@Test` 方法粘到了类的 `}` 外面且漏了静态导入，放回类内部并补齐 `assertThrows` / `assertTrue` 导入后测试全绿。

## 4. 一句话复盘 & 追问记录

- **我的收获 / 疑惑**：
  1. Java 没有幂运算符，`b^2` 这种方式不对；
  2. `""` 放前面：`"" + 'H'` 先拼出 `"H"`（`String`），后面每一步左操作数都是 `String`，所以一路按字符串拼成 `"Hi！"`；
  3. `""` 放后面：先算 `'H' + 'i'`，两边都是 `char`，发生数值提升转成 `int` 相加（`72 + 105 = 177`），再加 `65281` 得 `65458`，最后才和 `""` 拼成字符串 `"65458"`。
- **追问与纠偏**：
  - （暂记录）后续进入 `W01` 会系统接触 JUnit 5 单元测试（用断言自动替代肉眼看控制台输出）。

## 5. 下一步待办

- **下一单元（`S00-2` · `if/else` 与 `for/while` 循环）预热**：
  - 打开 `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_2_ControlFlowDemo.java` 完成控制流热身练习。
