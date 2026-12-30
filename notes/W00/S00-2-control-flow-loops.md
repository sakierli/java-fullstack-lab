# S00-2 学习笔记 · `if/else` 与 `for/while` 循环

## 1. 单元元数据

- **单元编号**：`S00-2`（所属周次：`W00`，阶段：热身（前置））
- **日期（CST / UTC+8）**：`2026-12-30`
- **实际档位**：M（90–120m 标准）
- **签到时间 / 签退时间**：`2026-12-30 15:48 CST` → `（补完单测并推送验收后补填）`
- **关联代码 / Git Commit**：`（提交后补填 Commit 哈希）`
- **当日状态**：`IN_PROGRESS`（代码与单测已就绪，待格式化审阅、推送 `main` 等 CI 绿灯后回填 Commit 与 `DONE`）

## 2. 跑通后的要点总结（2～3 条大白话，严禁抄书）

1. `if / else if / else` 是自上而下依次判断且严格互斥的链条，命中第一条后就会跳过剩余分支；因此更严格或用于拦截非法输入的条件（如越界判断 `guess > 100 || guess < 1`、`n >= 90`）必须写在最前面，否则会被大范围条件截走变成死代码。
2. `switch` 适合单个变量精确匹配几个固定常量（`case` 后不能写变量或比较表达式）；凡是涉及比大小、划区间或和变量动态比较都用 `if / else if`。JDK 14+ 推荐箭头写法 `->`（天然防穿透，不用写 `break`），代码块返回结果用 `yield`。
3. 提前知道明确次数或按索引遍历数组用 `for`（索引从 `0` 开始，条件写 `i < ns.length` 防越界）；不确定循环次数（如猜数字直到猜中）用 `while` / `while (true)` 配合 `break` 退出，并尽量避免在 `for` 循环体内手动篡改循环变量。

## 3. 动手编码 / 实验记录

- **实验路径 / 类名**：
  - `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_2_ControlFlowDemo.java`
  - `stage1-java-mysql/w00-warmup/src/test/java/com/lab/w00/S00_2_ControlFlowDemoTest.java`
- **验收进度核对**：
  - [x] 将今日 16 个练习拆分为独立 `static` 方法，在 `main` 中按需开关调用；
  - [x] 完成输入输出、`if/else`、`switch`/`yield`、`while`/`for`/`for-each`、莱布尼茨级数算 π、九九乘法表与猜数字游戏；
  - [x] 完成并记录多项真实踩坑实验（分支顺序错、差一/退出时机错、运算符优先级坑）；
  - [x] 抽出可测试纯方法（`buildMultiplicationTable(int n)` 与 `checkGuess(...)`，非法输入抛 `IllegalArgumentException`）；
  - [x] 在 `src/test/java/com/lab/w00/` 补齐 JUnit 5 单测（覆盖正常路径、边界值、`assertThrows(IllegalArgumentException.class, ...)`）；
  - [ ] 格式化代码，Conventional Commit 推送至 `main` 并等 CI 绿灯。
- **完成了哪些实验**：
  - 控制台输出与格式化（`print` / `println` / `printf`）、`Scanner` 输入及成绩变化百分比练习；
  - 分支判断实验：`ifOrder()` 验证分支顺序错位、`ifStringJudge()` 验证字符串内容比较用 `equals()` 与判空短路防 NPE、`switchYield()` 练习箭头 `->` 与 `yield`、`mora()` 用差值法实现石头剪刀布；
  - 循环与数组实验：`whileSum()`、`forSum()`、`forArray()`、`forEachArray()`、`forArrayReverse()`、`forEachArraySum()`，以及 `forCalculatePi()` 用莱布尼茨公式循环计算圆周率 π；
  - 九九乘法表（`multiplicationTable()`）：独立实现 9×9 乘法表并用 `%02d` 固定 2 位宽度对齐；
  - 猜数字游戏（`guessNumber()`）：基于 `while (true)` + `if / else if` 实现 `1~100` 猜数字，支持越界拦截、大小提示与猜题次数 `count` 统计；
  - 可测试纯方法抽取与异常校验：`buildMultiplicationTable(int n)` 与 `checkGuess(target, guess, attempt, maxAttempts)`（非法输入均抛 `IllegalArgumentException`），原手写版本在对应方法内注释保留对照；
  - 在 `S00_2_ControlFlowDemoTest` 中补齐 5 组 JUnit 5 单测，覆盖正常路径、`n = 1`/`9`、`1`/`100` 上下界、最后一次命中与次数耗尽以及 `assertThrows(IllegalArgumentException.class, ...)`，并跑通 `mvn test` 全绿。
- **遇到的报错、小坑与解决方式（含必做踩坑实验）**：
  - **分支顺序错（死代码）**：`ifOrder()` 中 `n >= 60` 写在 `n >= 90` 前面导致 `100` 分只输出“及格了”；`guessNumber()` 初版把 `guess > 100 || guess < 1` 写在 `guess > target` / `guess < target` 后面，导致非法越界输入全被大小分支截走。**修复**：将优先拦截/范围更窄的条件放到第一个 `if`。
  - **差一 / 退出时机错**：`multiplicationTable()` 初版将 `else if (y == 10) break;` 写在打印后且与 `if (x == 9)` 互斥，导致尾部多打印第 10 行；`forArray()` 中若写 `i <= ns.length` 会数组越界。**修复**：乘法表改为打印前判断 `if (y == 10) break;`（并批注记录双层 `for` 更标准的写法），数组遍历统一用 `i < ns.length`。
  - **运算符优先级坑**：`mora()` 生成随机出拳时写成 `1 + (int) Math.random() * 3`，由于 `(int)` 优先级高于 `*`，结果永远为 `1`（电脑只会出石头）。**修复**：加括号改为 `1 + (int) (Math.random() * 3)`。
  - **语法与控制流小坑**：
    - `if (x = 9)` 误用赋值号 `=` 报错（`if` 只接受 `boolean`），改为 `==`；
    - `switch` 中误写 `case choice = random:` / `case guess == target:` 报错（`case` 后只能放编译期常量），动态比较改用 `if / else if`；
    - 外部定义 `x` 后误写 `for (x;;)` 报 `Not a statement`，第 1 格需留空 `for (; x <= 9; x++)` 或写完整赋值 `for (x = 1; ...)`；
    - `guessNumber()` “大了”分支多写了 `continue;` 导致跳过底部 `"再试试："` 提示，删掉后大小分支行为一致；
    - `println(" |\n")` 叠加了自带换行与 `\n` 导致每行多出空行，去掉多余 `\n` 解决。

## 4. 一句话复盘 & 追问记录

- **我的收获 / 疑惑**：
  1. 学会把练习拆成独立的 `public static void` 方法，让 `main` 充当总开关按需注释/启用，代码整洁很多；
  2. 理清了 `print`（不换行）、`println`（自动换行）、`printf`（模板占位符格式化输出，需手动加 `\n`）的区别，以及 `%2d` / `%02d` 表示“最小宽度”（超宽时不截断而是原样撑宽）；
  3. 常用 `printf` 占位符速查：

     | 占位符 | 说明 |
     | --- | --- |
     | `%d` | 格式化输出整数（如 `%2d` 占 2 位右对齐，`%02d` 左侧补 0） |
     | `%x` | 格式化输出十六进制整数 |
     | `%f` | 格式化输出浮点数（如 `%.2f` 保留 2 位小数） |
     | `%e` | 格式化输出科学计数法表示的浮点数 |
     | `%s` | 格式化输出字符串 |
     | `%%` | 输出字面百分号 `%` |

- **追问与纠偏**：
  - `switch` vs `if/else`：能用 `switch` 的都能写成 `if/else`，但比大小、划区间或和变量动态比较只能用 `if/else`；多个独立 `if` 会串分支，用 `if / else if / else` 连起来才严格互斥；
  - `while` 与 `if/else` 不是二选一而是搭档：外层 `while` 管“是否重复”，里层 `if/else` 管“本轮走哪条分支”；
  - 批注待记优化：`mora()` 差值法应先校验输入 `1~3` 防止非法输入误判；`forArrayReverse()` 起始索引宜用 `ns.length - 1` 代替写死的 `4`；`guessNumber()` 中无占位符提示可用 `print`、重复的 `第%d次，` 可提到 `if` 前只写一次；
  - 异常校验与单测边界：给纯方法加入口参数检查并 `throw new IllegalArgumentException(...)`，在 JUnit 5 中用 `assertThrows(IllegalArgumentException.class, ...)` 断言异常抛出；`checkGuess` 中必须先判 `guess == target` 再判 `attempt == maxAttempts`，保证最后一次刚好猜中算 `HIT` 而非 `OUT_OF_ATTEMPTS`。

## 5. 下一步待办

- **完成 `S00-2` 验收收尾**：
  - 审阅本次代码与单测改动，按需在 IDEA 中执行重新格式化代码；
  - 使用 Conventional Commit 推送 `main` 并等待 GitHub Actions CI 绿灯；
  - 回填本笔记 Commit 哈希、签退时间与 `DONE` 状态，准备找 Gemini 验收。
- **下一单元（`S00-3` · 方法（参数/返回值）与数组）预热**：
  - 打开 `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_3_MethodAndArrayDemo.java`，完成求数组最大值和平均值的两个小方法练习。
