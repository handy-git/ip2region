package cn.handyplus.region.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class WhoisUtilTest {

    @Test
    public void getIpV4Region() {
        // ipv4
        String ipv4 = WhoisUtil.getIpRegion("223.5.5.5");
        Assertions.assertEquals("0|浙江省|杭州市|0|0", ipv4);
    }

    // @Test pconline 不支持 ipv6, 传入 ipv6 会返回其他 ipv4 的归属地, 结果不稳定
    public void getIpV6Region() {
        // ipv6 准确度极低 还一直变化
        String ipv6 = WhoisUtil.getIpRegion("2400:3200::1");
        Assertions.assertEquals("0|上海市|上海市|0|浦东新区", ipv6);
    }

}
