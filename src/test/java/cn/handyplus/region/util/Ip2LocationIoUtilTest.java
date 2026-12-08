package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import cn.handyplus.lib.core.StrUtil;
import cn.handyplus.region.constants.BaseIpConstants;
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
     * 解析保存的真实接口返回
     */
    @Test
    public void parseRegion() {
        String json = "{\"ip\":\"8.8.8.8\",\"country_code\":\"US\",\"country_name\":\"United States of America\",\"region_name\":\"California\",\"city_name\":\"Mountain View\",\"latitude\":37.38605,\"longitude\":-122.08385,\"zip_code\":\"94043\",\"time_zone\":\"-08:00\",\"asn\":\"15169\",\"as\":\"Google LLC\",\"is_proxy\":false}";
        Assertions.assertEquals("United States of America|California|Mountain View|Google LLC|0", Ip2LocationIoUtil.parseRegion(json));
    }

    /**
     * 内网地址返回内网标记
     */
    @Test
    public void parseRegionLocal() {
        String json = "{\"ip\":\"10.0.0.1\",\"country_code\":null,\"country_name\":null,\"region_name\":null,\"city_name\":null,\"asn\":null,\"as\":null,\"is_proxy\":false}";
        Assertions.assertEquals("0|" + BaseIpConstants.LOCAL + "|" + BaseIpConstants.LOCAL + "|0|0", Ip2LocationIoUtil.parseRegion(json));
    }

    /**
     * 空返回或非 JSON 返回不写入归属地
     */
    @Test
    public void parseRegionError() {
        Assertions.assertNull(Ip2LocationIoUtil.parseRegion(""));
        Assertions.assertNull(Ip2LocationIoUtil.parseRegion("Too Many Requests"));
    }

    /**
     * 配置 Key 后验证真实接口
     */
    @Test
    public void getIpRegion() {
        if (StrUtil.isEmpty(KEY)) {
            return;
        }
        String region = Ip2LocationIoUtil.getIpRegion("8.8.8.8");
        Assertions.assertEquals("United States of America|California|Mountain View|Google LLC|0", region);
    }

}
