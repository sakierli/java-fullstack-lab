package com.lab.w01.s01;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * S01 动手实验引导测试。
 *
 * <p>完成 {@link FieldLoggerDemo} 与 {@link ResourceReadDemo} 的 TODO 实现后，
 * 移除下方测试方法上的 {@link Disabled} 注解并运行验证。
 */
class S01PracticeTest {

    static class SampleItem {
        @LogField
        private final String sku;

        @LogField
        private final String name;

        private final String internalNote;

        SampleItem(String sku, String name, String internalNote) {
            this.sku = sku;
            this.name = name;
            this.internalNote = internalNote;
        }
    }

    @Test
    @Disabled("S01 动手实验：完成 FieldLoggerDemo 实现后移除此注解并运行验证")
    void extractLoggedFieldsReturnsOnlyAnnotatedFields() {
        SampleItem item = new SampleItem("SKU-1001", "机械键盘", "不应出现在日志中");

        Map<String, Object> fields = FieldLoggerDemo.extractLoggedFields(item);

        assertEquals(2, fields.size());
        assertEquals("SKU-1001", fields.get("sku"));
        assertEquals("机械键盘", fields.get("name"));
        assertFalse(fields.containsKey("internalNote"));
    }

    @Test
    @Disabled("S01 动手实验：完成 ResourceReadDemo 实现后移除此注解并运行验证")
    void readNonBlankLinesLoadsSampleFile() throws URISyntaxException {
        URL resource = getClass().getClassLoader().getResource("s01-sample.txt");
        assertNotNull(resource, "未找到测试资源文件 s01-sample.txt");

        List<String> lines = ResourceReadDemo.readNonBlankLines(Path.of(resource.toURI()));

        assertEquals(5, lines.size());
        assertEquals("SKU-1001,机械键盘,299.00", lines.get(0));
        assertEquals("SKU-1005,人体工学腕托,69.90", lines.get(4));
    }
}
