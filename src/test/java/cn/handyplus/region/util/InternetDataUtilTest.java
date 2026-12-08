package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import cn.handyplus.lib.core.StrUtil;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * InternetData IP 定位测试
 *
 * @author handy
 */
public class InternetDataUtilTest {

    private final static String KEY = TestEnvUtil.get("INTERNET_DATA_KEY");

    /**
     * 初始化 InternetData 测试配置
     */
    @BeforeAll
    public static void create() {
        BaseConstants.CONFIG = new YamlConfiguration();
        BaseConstants.CONFIG.set("internetDataKey", KEY);
    }

    /**
     * 配置 Key 后验证真实接口
     */
    @Test
    public void getIpRegion() {
        if (StrUtil.isEmpty(KEY)) {
            return;
        }
        // 有key
        String region = InternetDataUtil.getIpRegion("223.5.5.5");
        Assertions.assertEquals("China|0|0|Alibaba (US) Technology Co., Ltd.|0", region);
        String regionV6 = InternetDataUtil.getIpRegion("2400:3200::1");
        Assertions.assertEquals("China|0|0|Alibaba (US) Technology Co., Ltd.|0", regionV6);
        // 无key
        BaseConstants.CONFIG.set("internetDataKey", "");
        String region1 = InternetDataUtil.getIpRegion("223.5.5.5");
        Assertions.assertEquals("China|0|0|Alibaba (US) Technology Co., Ltd.|0", region1);
        String regionV61 = InternetDataUtil.getIpRegion("2400:3200::1");
        Assertions.assertEquals("China|0|0|Alibaba (US) Technology Co., Ltd.|0", regionV61);
    }

}
