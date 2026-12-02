package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * ipApi IP 定位测试
 *
 * @author handy
 */
public class IpApiUtilTest {

    /**
     * 初始化 ipApi 测试配置
     */
    @BeforeAll
    public static void create() {
        BaseConstants.CONFIG = new YamlConfiguration();
        BaseConstants.CONFIG.set("ipApiLang", "zh-CN");
    }

    /**
     * 验证中文归属地
     */
    @Test
    public void getIpRegion() {
        BaseConstants.CONFIG.set("ipApiLang", "zh-CN");
        // ipv4
        String ipv4 = IpApiUtil.getIpRegion("119.75.217.109");
        Assertions.assertEquals("中国|北京市|北京|Beijing Baidu Netcom Science and Technology Co., Ltd.", ipv4);
        // ipv6
        String ipv6 = IpApiUtil.getIpRegion("240e:e9:6002:1ac:0:ff:b07e:36c5");
        Assertions.assertEquals("中国|北京市|北京|China Telecom", ipv6);
    }

    /**
     * 验证英文归属地
     */
    @Test
    public void getIpRegionEn() {
        BaseConstants.CONFIG.set("ipApiLang", "en");
        // ipv4
        String ipv4 = IpApiUtil.getIpRegion("119.75.217.109");
        Assertions.assertEquals("China|Beijing|Beijing|Beijing Baidu Netcom Science and Technology Co., Ltd.", ipv4);
        // ipv6
        String ipv6 = IpApiUtil.getIpRegion("240e:e9:6002:1ac:0:ff:b07e:36c5");
        Assertions.assertEquals("China|Beijing|Beijing|China Telecom", ipv6);
    }

}
