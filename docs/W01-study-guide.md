# W01 学习速查指南 · Java 核心基础与集合框架底层

> **前置调整提醒（2026-12-28 同步自 Google Drive）**：学习方式已调整为 **Code-First（实践先行）**，并在 `W01` 前新增 **`W00`（`S00-1～S00-6`）Java 语法与动手热身周**。请先前往 [W00-warmup-guide.md](./W00-warmup-guide.md) 完成 `S00-1～S00-6` 热身，完成后再无缝回到本指南开始 `S01`（以下 `W01` 全部内容零删减保留，届时同样采用“先跑通小代码 → 改动观察 → 再查 JavaGuide 复盘”的顺序）。

> **开营日期**：`2026-12-28`（周一，时区 `Asia/Shanghai UTC+8`）  
> **所属阶段**：阶段 1（W01–W05 · Java 核心并发 / JVM + MySQL 深度调优）  
> **衔接游标**：完成 `W00 / S00-6` 后切入 `S01`（`W01-D1` · 泛型、注解、反射与异常体系）

---

## 一、接管工作区 3 步快速启动

1. **打开工作区**：在 IntelliJ IDEA 中选择 `Open` → 打开 `D:\java-fullstack-lab`。
2. **确认 JDK 21（重要）**：本机系统默认 `PATH` 为 JDK 11，而本项目 `pom.xml` 要求 `--release 17`。**请勿改动系统全局 `JAVA_HOME`**，只需在 IDEA 内为本仓指向 `D:\tools\jdk\temurin-21`：
   - `File` → `Project Structure` → `Project SDK` → 添加并选择 `D:\tools\jdk\temurin-21`
   - `Settings` → `Build, Execution, Deployment` → `Build Tools` → `Maven` → `Runner` → `JRE` → 选择 `D:\tools\jdk\temurin-21`
3. **验证环境全绿**：确认右侧 Maven 面板已加载 `w01-collections`，运行 `SmokeCheckTest` 或顶部运行配置 **`W01 Maven Test`**，看到绿灯即可开练。

> **命令行运行单测（PowerShell，仅当前窗口生效）**：
> ```powershell
> $env:JAVA_HOME = "D:\tools\jdk\temurin-21"
> mvn -f stage1-java-mysql/w01-collections/pom.xml test
> ```

---

## 二、今日单元 `S01`（`W01-D1`）精准派单卡片

- **当日主题**：泛型、注解、反射与异常体系
- **推荐档位**：M 档（90–120 分钟：读 45m → 休 10m → 练 45m → 验与提交 15m）；若当天忙碌可切 S 档（20–30m 保底不断档）
- **权威资料**：`https://javaguide.cn` → 「Java 基础」
  - 泛型擦除与通配符
  - 注解与反射核心 API
  - 异常体系（Checked vs Runtime）
  - **定量要求**：精读以上 3 个小节（约 3,000～3,500 字，限时 45 分钟）

### 3 个带着读的精读锚点问题

1. 为什么 Java 的泛型在编译后会被擦除，这会导致哪些运行时限制（如 `instanceof`、`new T()`、桥接方法）？
2. 自定义注解如果不写 `@Retention(RetentionPolicy.RUNTIME)`，反射还能在运行时读到它吗？为什么？
3. 什么情况下应该抛出受检异常（Checked Exception），什么情况下应该使用运行时异常（RuntimeException）？`try-with-resources` 底层依赖什么接口？

### 动手实操任务（骨架已就位，位于 `com.lab.w01.s01`）

1. 补全自定义注解 `LogField.java` 与反射读取字段工具类 `FieldLoggerDemo.java`；
2. 补全 `try-with-resources` 读取 `src/test/resources/s01-sample.txt` 的 `ResourceReadDemo.java`；
3. 打开 `S01PracticeTest.java`，移除 `@Disabled` 注解并跑通全部断言。

### 验收与收尾标准

- 合上笔记口述：「泛型擦除影响哪些场景」与「Error / Exception 区别」；
- 填写笔记：[S01-generics-annotation-reflection-exception.md](../notes/W01/S01-generics-annotation-reflection-exception.md)，并按需同步到 Google Docs；
- 执行 `git commit` 并 `git push` 到 GitHub，确认 Actions CI 亮绿灯。

---

## 三、W01 全周（`S01–S06`）任务速查表

| 单元 | 档位 | 当日主题 | 核心资料 | 动手练习与验收 |
| --- | --- | --- | --- | --- |
| `S01` (`W01-D1`) | M | 泛型、注解、反射与异常体系 | JavaGuide「Java 基础」 | `@LogField` + 反射读取工具、`try-with-resources` 读文件 |
| `S02` (`W01-D2`) | M | `ArrayList` 与 `LinkedList` 底层 | JavaGuide「Java 集合」+ JDK 源码 `grow()` | 对比 10 万条尾插/头插/随机读耗时，复现并修复 fail-fast |
| `S03` (`W01-D3`) | M | `HashMap` 1.8 底层与扩容 | JavaGuide「Java 集合」 | 断点单步观察 12 个碰撞 Key 链表→树化与扩容，手画 `put()` 流程 |
| `S04` (`W01-D4`) | M | `ConcurrentHashMap`、`LinkedHashMap` 与 `Stream` | JavaGuide「Java 集合」+ 廖雪峰函数式编程 | 实现 `MyLruCache`、`Stream` 分组求和 Top 3 及单测 |
| `S05` (`W01-D5`) | M | 查漏补缺 + 合规只读对照 + 刷题 | `W01_Java集合笔记` + LeetCode | 复盘 3 个卡点 + 只读观察集合写法（严禁外泄）+ LC 1 / 49 / 146 思路 |
| `S06` (`W01-D6`) | L | 周末实战与验收 | `W01_周末验收单` + Actions CI | 整合 `MyLruCache`、Stream 工具、HashMap 碰撞演示与边界单测，CI 绿灯 |

---

## 四、W01 周末验收 3 条硬标准

1. 不看笔记手画 `HashMap` 1.8 `put()` 全流程图，说清树化阈值 **8** 和 **64** 的原因；
2. 说清 `ArrayList` **1.5 倍扩容**与 `HashMap` 容量为 **2 的幂**的原因；
3. `mvn test` 全部通过 `MyLruCache` 与 `Stream` 聚合单元测试（含边界空值用例），且 GitHub Actions CI 绿灯。

---

## 五、云端文档与仓库入口

- **GitHub 学习仓库**：https://github.com/sakierli/java-fullstack-lab
- **00\_总纲与进度表（唯一实时进度主本）**：https://docs.google.com/document/d/1zBMQo9X6fuh7xuwjycloLaWqitRK6lkpzt2gcGAmBNw/edit
- **W01\_Java集合笔记**：https://docs.google.com/document/d/14aPSlmJhKT_BAVvcOqYt2iVgG5dtLoqiYzBJI_nG89I/edit
- **W01\_周末验收单**：https://docs.google.com/document/d/1GyPof5DEOUSnVN0zLcHMmUeNGefGgm-aCtTHDM2FN3U/edit

> **合规红线**：严禁向本仓库、笔记或 AI 对话提交任何外部商业源码、真实表结构 DDL、内网地址、日志原文、API Key 或凭据。
