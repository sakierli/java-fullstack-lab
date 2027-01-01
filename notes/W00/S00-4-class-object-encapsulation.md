# S00-4 学习笔记 · 类与对象、构造方法与封装

## 1. 单元元数据

- **单元编号**：`S00-4`（所属周次：`W00`，阶段：热身（前置））
- **日期（CST / UTC+8）**：`2027-01-01`
- **实际档位**：标准（见签到/签退时间）
- **签到时间 / 签退时间**：`2027-01-01 17:47 CST` → `2027-01-01 20:50 CST`
- **关联代码 / Git Commit**：待本人提交推送（`main`）
- **当日状态**：`DONE`

## 2. 跑通后的要点总结（2～3 条大白话，严禁抄书）

1. **构造方法是对象创建的初始化入口**：在 `new 类名(...)` 时自动触发，方法名必须与类名完全一致且不能写返回值类型（连 `void` 都不能写）。在有参构造里直接复用 `setter` 做参数校验，可以确保对象一出生就合法；只要手写了构造方法，编译器就不再自动赠送无参构造。
2. **`private` + 标准 `getter`/`setter` 才是完整封装**：把字段藏成 `private` 后，外部无法直接绕过校验篡改数据（直接赋值编译就报错）；`getter`/`setter` 必须按字段拆成独立方法（如 `getName()`、`getPrice()`、`getStock()`），才能保留字段原本类型并享受编译期检查，不能合写成一个返回 `String` 的通用方法。
3. **对象引用与动态容器**：`ArrayList<Product>` 存的是各个商品对象的引用，选定商品后用 `Product selected = products.get(choice - 1)` 接住，再统一调用 `selected.restock(...)` / `selected.deduct(...)` 即可精准改动这一件商品而不影响其他对象；重写父类方法（如 `toString()`）时加 `@Override` 可让编译器兜底防拼写错。

## 3. 动手编码 / 实验记录

- **实验路径 / 类名**：
  - `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/Product.java`
  - `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_4_ProductClassDemo.java`（复用仓库已有文件，对应派单中的 `S00_4_ProductDemo.java`）
  - `stage1-java-mysql/w00-warmup/src/test/java/com/lab/w00/ProductTest.java`
- **验收进度核对**：
  - [x] 新建并完善 `Product.java`：包含 `private` 字段 `name`、`price`、`stock`，构造方法、getter/setter、`toString()`，以及 `restock(int qty)` 和 `deduct(int qty)`；
  - [x] 复用 `S00_4_ProductClassDemo.java`：创建 `computer`、`phone` 2 个独立 `Product` 对象，演示属性修改与打印；
  - [x] 必做校验（手敲 `throw new IllegalArgumentException(...)`）：构造方法和 setter 拦住 `name` 为 `null`/空白、`price < 0`、`stock < 0`；
  - [x] 必做校验（手敲 `throw new IllegalArgumentException(...)`）：`deduct(int qty)` 拦住 `qty <= 0` 和超扣（抛异常且原库存不能变）；
  - [x] 必做实验：故意直接访问 `private` 字段观察编译报错；验证修改 `productA` 不影响 `productB`；
  - [x] 单元测试：补齐 `ProductTest.java`（6 组用例），覆盖正常创建读写、对象隔离、非法参数 `assertThrows`、恰好扣至 `0` 及超扣后原库存不变，`mvn test` 全绿（19/19 通过）；
  - [x] （条件项：已由 Antigravity 补齐单测）本人已学习并读懂 `ProductTest.java` 每条断言，并完成改坏 1 行主代码确认变红后恢复的自验；
  - [x] 写好本篇笔记 `notes/W00/S00-4-class-object-encapsulation.md`；
  - [x] （遗留项）已把 commit `e9bb994` 补进 `notes/W00/S00-3-methods-and-arrays.md`。
- **签退后本人处理事项**：
  - [x] IDE 中 `Ctrl + Alt + L` 格式化代码，提交并推送至远端，等待 CI 绿灯；
  - [x] 推送完成后喊 Gemini 验收，配合签退抽查 1–2 行。
- **完成了哪些实验**：
  - **`Product` 封装与业务方法实现**：定义 `private` 字段 `name`、`price`、`stock`，有参构造调用 `setStock` / `setName` / `setPrice` 复用校验；`setName` 用 `name == null || name.isBlank()` 拦截 `null`、空串与纯空格；`restock(int qty)` 拦截 `qty <= 0`；`deduct(int qty)` 先判断 `qty <= 0` 和 `qty > this.stock` 再扣减，确保超扣时原库存不变且允许恰好扣至 `0`；重写 `@Override toString()`。
  - **控制台交互式库存演示（`S00_4_ProductClassDemo`）**：创建 `computer`（三参构造）与 `phone`（无参构造 + setter）2 个独立对象，提前用 `ArrayList<Product>` 动态存管并循环打印，通过 `Product selected = products.get(choice - 1)` 接住选中对象进行补货/扣库存演示。
  - **构造方法与重载预热**：在 `S00_4_ProductClassDemo` 内编写静态内部类 `Person`（有参构造）与 `Person1`（单参/双参 `setName` 重载）。
  - **`private` 访问权限实验**：在 `S00_4_ProductClassDemo` 中故意写 `computer.stock = -1;` 验证编译报错并注释保留。
  - **JUnit 5 单元测试（`ProductTest`）**：由 Antigravity 按约定补齐 6 组用例并运行 `mvn -f stage1-java-mysql/w00-warmup/pom.xml test`，`w00-warmup` 共 19 条测试全部通过（0 失败、0 错误、0 跳过）。
- **遇到的报错、小坑与解决方式（含必做踩坑实验）**：
  - **非静态内部类在 `main` 中实例化报错**：在 `S00_4_ProductClassDemo` 内写了未加 `static` 的 `class Person`，在 `static main` 里 `new Person(...)` 报 `java: 无法从静态上下文中引用非静态 变量 this`。**修复**：改为 `static class Person`（同时也避免挪到类外与 `S00_3_MethodAndArrayDemo.java` 中同包平级 `class Person` 冲突）。
  - **误把 getter 合写成 `getter(String txt)`**：初版按字段名字符串返回 `String`，既丢失 `double`/`int` 真实类型又失去编译期检查，且误用 `txt == ""` 比较字符串。**修复**：拆分为标准 `getName()`、`getPrice()`（返回 `double` 而非包装类 `Double`）、`getStock()`。
  - **有参构造漏校验 & `setName` 漏拦纯空格**：初版有参构造直接 `this.xxx = xxx` 跳过了校验，`setName` 用 `name.equals("")` 拦不住 `"   "`。**修复**：有参构造改为调用 `setName` / `setPrice` / `setStock`，`setName` 改用 `name == null || name.isBlank()`。
  - **基本类型 `int` 不能 `== null` 与编号差一**：`int choice` 写 `choice == null` 编译报红（仅引用类型可为 `null`）；编号从 `1` 开始时上界误写为 `products.size() - 1`。**修复**：删掉 `choice == null`，上界改为 `choice > products.size()`。
  - **`List` 误用数组下标 `[]`**：对 `List<Product>` 写 `products[choice - 1]` 编译报错，且不确定如何分辨调用哪个对象的方法。**修复**：改用 `Product selected = products.get(choice - 1)` 接住对象引用，直接对 `selected` 调用 `restock` / `deduct`。
  - **必做 `private` 字段实验**：在 `S00_4_ProductClassDemo` 中写 `computer.stock = -1;` 触发编译报错 `java: stock 在 com.lab.w00.Product 中是 private 访问控制`，验证封装边界后注释保留。
  - **超扣异常文案反转**：初版 `deduct` 超扣提示写了 `"qty can't be less than stock"`，已修正为 `"qty can't exceed stock"`。

## 4. 一句话复盘 & 追问记录

- **我的收获 / 疑惑**：
  1. 构造方法就是对象的创建入口：外部通过 `new` 传参，构造方法把关初始化，拿到引用变量后即可随时调用对象的方法；
  2. 理清了类的组织方式：正式业务类单独建 `.java` 文件（如 `Product.java`），只在当前类用的小辅助类写成 `static class` 静态内部类，尽量少在同一文件平级写多个类；
  3. 理解了 `@Override` 的作用（编译期检查重写方法签名，防 `toString` 拼错静默失效）以及 `ArrayList` 的基础增删查（`add` / `remove` / `get` / `size`，遍历中不能在增强 `for` 里直接 `remove`）；
  4. 学会用 `Product selected = products.get(choice - 1)` 接住选中对象引用，直接操作对应对象而无需按变量名写分支。
- **追问与纠偏**：
  - IDEA 右上角运行配置切到 `Current File` 可默认运行当前文件，快捷键 `Ctrl + Shift + F10` 可直接运行当前文件。
  - 当前 `Product` 仍保留了无参构造 `public Product() {}` 供 `Demo` 演示 `phone` 的 setter 赋值；正式业务里若不想允许先创建 `name == null` 的半成品对象，可去掉无参构造统一走三参构造。

## 5. 下一步待办

- **本人签退后收尾**：在 IDEA 中 `Ctrl + Alt + L` 格式化代码，自行提交并推送至 `main`，确认 GitHub Actions CI 绿灯后喊 Gemini 验收并完成 1–2 行抽查。
- **下一单元（`S00-5` · `List` 与 `Map` 集合基础）预热**：打开 `stage1-java-mysql/w00-warmup/src/main/java/com/lab/w00/S00_5_ListAndMapDemo.java`，系统学习今天已提前用到的 `ArrayList` 与 `HashMap`。
