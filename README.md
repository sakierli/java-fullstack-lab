# Java Full-Stack & AI Engineering Lab

![Weekly Verify CI](https://github.com/sakierli/java-fullstack-lab/actions/workflows/weekly-verify.yml/badge.svg)

个人 20 周（5 个月）**Java 偏后端全栈 + AI Agent 工程化**学习实验仓库。

## 学习路线图

| 阶段 | 周次 | 核心主题 |
| --- | --- | --- |
| 阶段 1 | W01–W05 | Java 核心集合 / JUC 并发 / JVM 排障 + MySQL 索引调优 / MVCC / 锁 |
| 阶段 2 | W06–W10 | Spring Boot 3 / Redis / RocketMQ (Outbox) / Spring Cloud Alibaba / Docker & CI/CD |
| 阶段 3 | W11–W13 | TypeScript + Vue 3 全家桶 + 前后端全栈联调 |
| 阶段 4 | W14–W17 | 脱敏标杆项目 `Mini-SCM`（并发防超卖 / 不可变账本对账）+ Spring AI Agent + 压测 |
| 阶段 5 | W18–W20 | 高频八股场景串联 / 算法手撕 / 简历与模拟面试 |

## 目录结构

```text
java-fullstack-lab/
├── .github/workflows/
│   └── weekly-verify.yml          # 自动机检：防泄密 + Java 单测 + 前后端检查
├── notes/                         # 每日原理笔记与 Mermaid 流程图
├── weekly-review/                 # 周末验收记录与复盘摘要
├── docs/                          # 架构图、ADR 与压测报告
├── stage1-java-mysql/
│   └── w01-collections/           # W01 Maven + JUnit 5 初始模板
├── stage2-middleware/             # W06–W10 中间件与微服务实验
├── mini-scm-backend/              # W06 起步的 Spring Boot 3 标杆项目后端
└── mini-scm-frontend/             # W11 起步的 Vue 3 + TypeScript 前端
```

## 快速开始

需要本地安装 **JDK 17+** 与 **Maven 3.9+**。运行 W01 单元测试：

```bash
mvn -f stage1-java-mysql/w01-collections/pom.xml test
```

## 自动化验收（CI）

每次推送到 `main` / `master` 或提交 PR 时，GitHub Actions 会自动执行 [weekly-verify.yml](.github/workflows/weekly-verify.yml)：

1. **安全与防误泄检查**：扫描常见明文密钥与私钥特征，拦截误提交；
2. **阶段实验单测**：自动发现并运行 `stage1-java-mysql/*/pom.xml`、`stage2-middleware/*/pom.xml` 下的 Maven 测试；
3. **后端检查**：`mini-scm-backend/pom.xml` 就绪后自动运行 `mvn -B test`；
4. **前端检查**：`mini-scm-frontend/package.json` 就绪后自动运行 `npm ci && npx vue-tsc --noEmit && npm run build`。

## 安全与脱敏承诺

本仓库仅用于个人通用技术学习与脱敏项目演示，**严禁提交任何外部商业源码、真实表结构、内网地址、日志原文、API Key 或凭据**。
