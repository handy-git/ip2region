package cn.handyplus.region.util;

import cn.handyplus.lib.core.StrUtil;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * 测试密钥读取工具
 * <p>
 * 优先级: 环境变量 > 系统属性 > 项目根目录 .env 文件
 *
 * @author handy
 */
public class TestEnvUtil {

    /**
     * 读取项目根目录的 .env 文件
     */
    private static final String ENV_FILE = ".env";

    /**
     * 读取测试密钥
     *
     * @param name 变量名
     * @return 变量值, 未配置返回空串
     */
    public static String get(String name) {
        String value = System.getenv(name);
        if (StrUtil.isNotEmpty(value)) {
            return value;
        }
        value = System.getProperty(name);
        if (StrUtil.isNotEmpty(value)) {
            return value;
        }
        return getFromEnvFile(name);
    }

    /**
     * 从 .env 文件读取
     *
     * @param name 变量名
     * @return 变量值, 未找到返回空串
     */
    private static String getFromEnvFile(String name) {
        Path path = Paths.get(ENV_FILE);
        if (!Files.exists(path)) {
            return "";
        }
        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
            for (String line : lines) {
                String text = line.trim();
                if (text.startsWith("#") || !text.startsWith(name + "=")) {
                    continue;
                }
                return text.substring(name.length() + 1).trim().replace("\"", "").replace("'", "");
            }
        } catch (IOException ignored) {
        }
        return "";
    }

}
