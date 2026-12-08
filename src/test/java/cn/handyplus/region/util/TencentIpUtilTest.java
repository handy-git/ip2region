package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import cn.handyplus.lib.core.StrUtil;
import org.bukkit.configuration.file.YamlConfiguration;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

/**
 * 腾讯地图 IP 定位测试
 *
 * @author handy
 */
public class TencentIpUtilTest {

    private final static String APP_KEY = TestEnvUtil.get("TENCENT_APP_KEY");
    private final static String APP_SECRET = TestEnvUtil.get("TENCENT_APP_SECRET");

    /**
     * 初始化腾讯地图测试配置
     */
    @BeforeAll
    public static void create() {
        BaseConstants.CONFIG = new YamlConfiguration();
        BaseConstants.CONFIG.set("tencentAppKey", APP_KEY);
        BaseConstants.CONFIG.set("tencentAppSecret", APP_SECRET);
    }

    /**
     * 配置凭证后验证真实接口, 腾讯地图不支持 ipv6
     */
    @Test
    public void getIpRegion() {
        if (StrUtil.isEmpty(APP_KEY) || StrUtil.isEmpty(APP_SECRET)) {
            return;
        }
        String region = TencentIpUtil.getIpRegion("223.5.5.5");
        Assertions.assertEquals("中国|浙江省|杭州市|0|0", region);
    }

}
