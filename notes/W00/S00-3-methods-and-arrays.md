# S00-3 学习笔记 · 方法（参数/返回值）与数组

## 1. 单元元数据

- **单元编号**：`S00-3`（所属周次：`W00`，阶段：热身（前置））
- **日期（CST / UTC+8）**：`2026-12-31`
- **实际档位**：M（90–120m 标准）
- **签到时间 / 签退时间**：`2026-12-31 18:58 CST` → `2026-12-31 22:57 CST`
- **关联代码 / Git Commit**：`e9bb994`（`main`）
- **当日状态**：`DONE`

## 2. 跑通后的要点总结（2～3 条大白话，严禁抄书）

1. 数组是引用类型：变量里存的是内存地址。在方法或另一变量里改数组内部元素（如 `nums[0] = 999` 或 `nstemp = ns` 后改 `ns[j]`），所有持有同一引用的地方都会跟着变；而给变量本身重新 `=` 赋值（如 `bob = "Alice"` 或 `nums = new int[]{...}`）只是换了指向，不影响别人手里原有的引用（`String` 本身不可变同理）。
2. 纯方法的入口校验（`if (nums == null || nums.length == 0) throw new IllegalArgumentException(...)`）必须写在访问 `nums[0]` **之前**；求最大值初始值要取 `nums[0]`（不能写 `0`，否则全负数会出错）；求平均值要先用 `long` 累加防 `int` 溢出，最后用 `(double) sum / nums.length` 防止 `long / int` 整数截断。
3. `static` 成员属于类图纸本身（无需 `new`、方法里没有 `this`），非 `static` 成员属于具体对象（编译器隐含传入 `this` 指向点号 `.` 左边的调用对象）；`static` 方法不能直接访问非 `static` 字段。此外，一个 `.java` 文件里最多只能有一个与文件名完全同名的 `public` 顶级类。

## 3. 动手编码 / 实验记录

- **实验路径 / 类名**：
  - `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_3_MethodAndArrayDemo.java`
  - `stage1-java-mysql/w00-warmup/src/test/java/com/lab/w00/S00_3_MethodAndArrayDemoTest.java`
- **验收进度核对**：
  - [x] 跑通 `S00_3_MethodAndArrayDemo`，拆出两个纯方法 `max(int[] nums)` 与 `average(int[] nums)`，循环一律使用 `nums.length`；
  - [x] 完成全部必做边界：手敲 `nums == null || nums.length == 0` 抛 `IllegalArgumentException`，最大值初值取 `nums[0]` 覆盖全负数/单元素/重复值，平均值改用 `long` 累加 + `(double)` 除防溢出与截断；
  - [x] 在 `S00_3_MethodAndArrayDemoTest` 中验证方法内改数组元素影响调用方、重赋值形参不影响调用方，以及 `Integer.MAX_VALUE` / `Integer.MIN_VALUE` 防溢出；
  - [x] 额外完成数组遍历/倒序/排序练习、交互式控制台菜单，以及 `City` / `Person` 面向对象封装预热；
  - [x] 新建 `S00_3_MethodAndArrayDemoTest.java` 补齐 6 组 JUnit 5 单测并跑通 `mvn test` 全绿；
  - [x] （提交前自验）通读每条断言，故意改坏 1 行主代码（如去掉 `(double)` 或把 `long` 改回 `int`）确认单测变红后改回；
  - [x] （提交收尾）`Ctrl + Alt + L` 格式化代码，用规范 Conventional Commit 推送至 `main` 并确认 Actions CI 绿灯。
- **完成了哪些实验**：
  - **核心纯方法**：`max(int[] nums)` 与 `average(int[] nums)`，涵盖判空/空数组异常保护、`nums[0]` 打擂台求最大、`long` 累加防溢出与 `(double)` 浮点除法。
  - **控制台交互小工具**：`main` + `getScanner()` + `printArr()` 实现二级菜单选择功能与测试数组（`arrNormal`、`arrNegative`、`arrSingle`、`arrEmpty`、`arrNull`）。
  - **数组与排序练习**：`forEachArray()`、`printArray()`、`reverseOrderArray()`、`sortArray()`（`Arrays.sort` 升序 + 双指针原地倒序）。
  - **面向对象预热**：`objectPractise()`（`City`）、`objectPractise2()`（验证 `private` 字段直接访问报错）、`methodPractise()`（`Person` 的 getter/setter 与入参校验）。
  - **JUnit 5 单元测试**：`S00_3_MethodAndArrayDemoTest` 覆盖常规（含重复值）、全负数、单元素、中间最大值、`int` 极值、`1.5` 浮点均值防截断、`Integer.MAX_VALUE`/`Integer.MIN_VALUE` 防溢出、`null`/空数组抛异常以及引用传递对比实验。
- **遇到的报错、小坑与解决方式（含必做踩坑实验）**：
  - **引用共享覆盖 & 方法改数组元素实验**：`sortArray()` 中初版写 `int[] nstemp = ns;` 并没有复制出新数组，而是两个变量指向同一块数组内存，写入 `ns[j]` 时顺带覆盖了 `nstemp` 前半段原数据（同理，在方法内执行 `nums[0] = 999` 会直接改到调用方原数组）。**修复**：改用双指针头尾交换（或 `Arrays.copyOf` 复制独立数组）；纯方法 `max` / `average` 不改动入参数组。
  - **判空顺序错导致异常类型不对**：初版把 `int maxnum = nums[0];` 写在 `if (nums == null || nums.length == 0)` 前面，传空数组 `{}` 时先触发 `ArrayIndexOutOfBoundsException` 而非 `IllegalArgumentException`。**修复**：先把判空抛异常放最前面，再初始化 `int maxnum = nums[0];`。
  - **`long / int` 整数截断**：把 `sumnum` 从 `double` 改成 `long` 防溢出后，若直接 `return sumnum / nums.length;` 会触发整数除法截断（如 `20L / 6` 变 `3.0`）。**修复**：改为 `return (double) sumnum / nums.length;`。
  - **`for` 头部重复声明类型**：`for (int i = ..., int j = 0, int n; ...)` 编译报错。**修复**：`int` 只能写一次（`for (int i = ..., j = 0; ...)`），临时变量放循环体内部。
  - **同一文件多个 `public` 顶级类**：在 `S00_3_MethodAndArrayDemo.java` 末尾写 `public class City` 报红。**修复**：去掉 `public` 改为包内可见类 `class City`（正式项目则单独建 `City.java`）。
  - **`static` 访问非 `static` 与局部变量未初始化**：`main` 直接打印实例字段 `maxnum` 报错；将 `maxnum` 挪入方法后未初始化直接 `return` 报错。**修复**：工具方法加 `static` 并通过返回值输出，局部变量在判空后直接用 `nums[0]` 初始化。
  - **重复调用 `sc.nextInt()` / `getScanner()` 与死循环**：在 `if / else if` 里多次调用 `getScanner()` 会反复阻塞等待输入；`for (;;)` 没写 `break` 导致死循环。**修复**：每轮只调用一次并存入 `choice1` / `choice2`，分支完成后 `break;` 退出。
  - **备注（后续可选优化）**：当前交互菜单中选 4/5 未用 `try/catch` 兜住异常会中断程序、`getScanner()` 每次新建 `Scanner` 且未防非数字输入、`choice1 == 1/2` 分支有重复结构（后续可用二维数组 `TEST_ARRAYS[choice2 - 1]` 简化）。

## 4. 一句话复盘 & 追问记录

- **我的收获 / 疑惑**：
  1. 用自己的话理清了引用传递 vs 重新赋值：

     | 写法 | 改的是什么 | 会影响另一方吗？ |
     | --- | --- | --- |
     | `arr[0] = "Alice"` / `nums[0] = 999` | 原数组**里面的元素**（地址不变） | **会** |
     | `arr = new String[]{"Alice"}` | `arr` 变量**本身的指向**（换了新地址） | **不会** |
     | `bob = "Alice"` | `bob` 变量**本身的指向**（`String` 不可变，换了新地址） | **不会** |

  2. `this` 不是 `new Person()`，而是**点号 `.` 左边正在调用方法的那个对象自己**；
  3. `static` 像“汽车图纸”全类共享一份，不加 `static` 像“每一辆具体的车”，必须先 `new` 对象才能用；
  4. `printf` 输出数组没有专用占位符，配合 `Arrays.toString(arr)` 用 `%s` 输出。
- **追问与纠偏**：
  - `sortArray()` 双指针交换注释里的“指针对齐 / 更换原指针”实际交换的是基本类型数组两个下标里的**数值**，不是指针。
  - 验收时提醒：虽然文件命名是 `S00_3_MethodAndArrayDemo.java`（与指南一致的单数名），与任务说明中的复数名略有差异，沿用仓库原有骨架即可。
  - 昨天 `S00-2` 的 `inOutPractise()` 分母、`forArrayReverse()` 起始索引、`mora()` 校验及笔记 `DONE` 状态均已在 commit `83355fc` 完成收尾。

## 5. 下一步待办

- **下一单元（`S00-4` · 类与对象、构造方法、`private` 与 getter/setter）预热**：
  - 打开 `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_4_ProductClassDemo.java`，编写简易 `Product` 类（今天已提前练习 `City` 与 `Person` 封装，明天聚焦构造方法与对象封装访问）。
