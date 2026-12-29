package com.lab.w01.s01;

import java.nio.file.Path;
import java.util.List;

/**
 * S01 动手实验：使用 try-with-resources 安全读取文本文件。
 */
public final class ResourceReadDemo {

    private ResourceReadDemo() {
    }

    /**
     * 按 UTF-8 编码读取文件中的所有非空行（去除首尾空白）。
     *
     * <p>TODO 实现步骤提示：
     * 1. 处理 filePath 为 null 的边界情况；
     * 2. 使用 try (BufferedReader reader = Files.newBufferedReader(filePath, StandardCharsets.UTF_8)) 自动关闭资源；
     * 3. 循环 reader.readLine()，过滤掉空行/纯空白行，保留 trim 后的内容；
     * 4. 捕获 IOException，并思考：应该包装成 UncheckedIOException 抛出，还是在方法签名上 throws IOException？
     */
    public static List<String> readNonBlankLines(Path filePath) {
        throw new UnsupportedOperationException("TODO: 完成 S01 try-with-resources 读取文件实现");
    }
}
