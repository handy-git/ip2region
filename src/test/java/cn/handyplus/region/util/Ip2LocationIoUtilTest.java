package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * IP2Location.io IP 定位测试
 */
public class Ip2LocationIoUtilTest {

    private final static String KEY = TestEnvUtil.get("IP2LOCATION_IO_KEY");

    /**
     * 初始化 IP2Location.io 测试配置
     */
    @BeforeAll
    public static void create() {
        BaseConstants.CONFIG = new YamlConfiguration();
        BaseConstants.CONFIG.set("ip2locationIoKey", KEY);
    }

    /**
     * 配置 Key 后验证真实接口
     */
    @Test
    public void getIpRegion() {
        String ipv4 = Ip2LocationIoUtil.getIpRegion("119.75.217.109");
        Assertions.assertEquals("China|Beijing|Beijing|Beijing Baidu Netcom Science and Technology Co. Ltd.|0", ipv4);

        String ipv6 = Ip2LocationIoUtil.getIpRegion("240e:e9:6002:1ac:0:ff:b07e:36c5");
        Assertions.assertEquals("China|Hainan|Danzhou|CHINANET Nanjing Jishan IDC network|0", ipv6);
    }

}
