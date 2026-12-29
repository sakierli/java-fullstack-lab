# W00 热身指南 · Java 语法与动手热身（Code-First / 实践先行）

> **同步日期**：`2026-12-28`（同步自 Google Drive 唯一事实源 `00_总纲与进度表`）  
> **所属阶段**：热身（前置缓冲，零删减后续 `W01–W20` / `S01–S120` 全部内容）  
> **当前游标**：`W00` / `S00-1`（`today_status`: `PENDING`）

---

## 一、为什么做了这次调整？

第一天直接从大段抽象概念和源码原理切入容易晦涩卡壳，因此从 `2026-12-28` 起全面切换为 **Code-First（实践先行）**：

1. **先跑代码**：打开 IDEA，直接点绿三角写并跑通 **15–30 行**小代码；
2. **改动观察**：主动改 1–2 处类型、边界或输入，亲眼看看输出变化和报错信息；
3. **提炼要点**：合上资料记 **2–3 条**自己能说清的大白话要点；
4. **按需复盘**：**JavaGuide** 改为“代码跑通后的复盘字典 / 面试查漏工具”，不再从零冷读抽象八股。

---

## 二、`S00-1 ～ S00-6` 热身单元速查表

> 模块路径：`stage1-java-mysql/w00-warmup/`（GitHub Actions 会自动发现并运行本模块的 `mvn test`）

| 单元 | 档位 | 当日主题 | 对应起手文件 | 动手任务与 Code-First 步骤 | 过关标准 |
| --- | --- | --- | --- | --- | --- |
| `S00-1` | S/M | Hello World、变量、基本数据类型与运算符 | [S00\_1\_VariablesDemo.java](../stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_1_VariablesDemo.java) | 跑通 `main`，定义姓名/年龄/身高等变量，打印个人信息并做简单算术运算；改 1 个类型或除零观察报错/结果 | 代码可运行、输出清晰，能说清 `int`/`double`/`String` 区别与 1 条踩坑 |
| `S00-2` | S/M | `if/else` 与 `for/while` 循环 | [S00\_2\_ControlFlowDemo.java](../stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_2_ControlFlowDemo.java) | 写一个小工具（猜数字游戏或九九乘法表二选一），试着改动循环边界观察输出变化 | 独立跑通并完成 1 次条件或边界改动，记 2 条要点 |
| `S00-3` | S/M | 方法（参数/返回值）与数组 | [S00\_3\_MethodAndArrayDemo.java](../stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_3_MethodAndArrayDemo.java) | 编写求数组最大值和平均值的两个小方法并在 `main` 中调用；故意传不同数组测试 | 能拆出独立方法、正确传参返回值并处理基本数组遍历 |
| `S00-4` | S/M | 类与对象、构造方法、`private` 与 getter/setter | [S00\_4\_ProductClassDemo.java](../stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_4_ProductClassDemo.java) | 写简易 `Product` 类（名称、价格、库存等字段），通过构造方法创建 2 个对象并调用 getter/setter 修改与打印 | 跑通对象创建与封装访问，能用自己的话说清“类”和“对象” |
| `S00-5` | S/M | `ArrayList` 与 `HashMap` 基础增删改查 | [S00\_5\_ListAndMapDemo.java](../stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_5_ListAndMapDemo.java) | 用 `ArrayList` + `HashMap` 写命令行简易商品/库存清单，完成添加、查询、修改库存、删除四步演示 | 增删改查全部跑通，能说出什么时候用 List、什么时候用 Map |
| `S00-6` | S/M | `try/catch` 异常初体验 + 综合串联提交 | [S00\_6\_TryCatchDemo.java](../stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_6_TryCatchDemo.java) | 在商品清单里人为制造 1 个异常（如空指针或数字解析失败）并用 `try/catch` 兜住打印友好提示，整理代码 commit 推送至 GitHub | 综合小项目可运行且有 1 条 GitHub 提交记录，准备切入 `S01` |

### 入门参考资源（查语法用，不用死背）

- [廖雪峰 Java 教程](https://liaoxuefeng.com/books/java/introduction/index.html)
- [菜鸟教程 Java 教程](https://m.runoob.com/java/java-tutorial.html)

---

## 三、下次接管工作区如何开始 `S00-1`

1. 打开 IDEA 的 `D:\java-fullstack-lab`，在右侧 **Maven 面板点一下刷新图标**，确认同时看到 `w00-warmup` 与 `w01-collections`；
2. 打开 [S00\_1\_VariablesDemo.java](../stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_1_VariablesDemo.java)，直接点击行号旁边的**绿色小三角**跑起来；
3. 按文件里的 TODO 写 15–30 行小代码，改一改再跑一遍，完成后把 2–3 条收获记到 [S00-1-hello-variables-operators.md](../notes/W00/S00-1-hello-variables-operators.md)；
4. 完成后即可顺次推进 `S00-2 ～ S00-6`，全部跑通后无缝切入 [W01-study-guide.md](./W01-study-guide.md) 的 `S01`。

> **命令行运行 `w00-warmup` 测试（PowerShell）**：
> ```powershell
> $env:JAVA_HOME = "D:\tools\jdk\temurin-21"
> mvn -f stage1-java-mysql/w00-warmup/pom.xml test
> ```

---

## 四、云端文档与仓库入口

- **GitHub 学习仓库**：https://github.com/sakierli/java-fullstack-lab
- **00\_总纲与进度表（唯一实时进度主本）**：https://docs.google.com/document/d/1zBMQo9X6fuh7xuwjycloLaWqitRK6lkpzt2gcGAmBNw/edit

> **合规红线**：严禁向本仓库、笔记或 AI 对话提交任何外部商业源码、真实表结构 DDL、内网地址、日志原文、API Key 或凭据。
