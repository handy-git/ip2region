package cn.handyplus.region.util;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

/**
 * InternetData 响应解析测试
 *
 * @since 2.4.2
 */
public class InternetDataUtilTest {

    /**
     * 不填 Key 的响应只有国家和网络
     */
    @Test
    public void parseRegionWithoutKey() {
        String json = "{\"ip\":\"119.75.217.109\",\"is_bogon\":false,\"is_tor\":false,\"is_relay\":false,\"is_anycast\":false,"
                + "\"location\":{\"continent\":\"AS\",\"continent_name\":\"Asia\",\"country\":\"CN\",\"country_name\":\"China\",\"timezone\":\"Asia/Shanghai\"},"
                + "\"asn\":{\"asn\":38365,\"name\":\"Beijing Baidu Netcom Science and Technology Co., Ltd.\",\"domain\":\"baidu.com\",\"prefix\":\"119.75.208.0/20\",\"country\":\"CN\",\"rpki_status\":\"valid\"},\"hostname\":\"\"}";
        Assertions.assertEquals("China|0|0|Beijing Baidu Netcom Science and Technology Co., Ltd.|0", InternetDataUtil.parseRegion(json));
    }

    /**
     * 填写 Key 后多了省份和城市
     */
    @Test
    public void parseRegionWithKey() {
        String json = "{\"ip\":\"8.8.8.8\",\"is_bogon\":false,"
                + "\"location\":{\"continent\":\"NA\",\"country\":\"US\",\"country_name\":\"United States\",\"region\":\"California\",\"city\":\"Mountain View\",\"postal_code\":\"94040\",\"latitude\":37.38605,\"longitude\":-122.08385},"
                + "\"asn\":{\"asn\":15169,\"name\":\"Google LLC\",\"domain\":\"google.com\"}}";
        Assertions.assertEquals("United States|California|Mountain View|Google LLC|0", InternetDataUtil.parseRegion(json));
    }

    /**
     * 内网IP
     */
    @Test
    public void parseRegionBogon() {
        String json = "{\"ip\":\"192.168.1.5\",\"is_bogon\":true,\"location\":{\"country\":\"\",\"country_name\":\"\"},\"asn\":{\"asn\":0,\"name\":\"\"}}";
        Assertions.assertEquals("0|内网IP|内网IP|0|0", InternetDataUtil.parseRegion(json));
    }

    /**
     * 未获取到数据
     */
    @Test
    public void parseRegionEmpty() {
        Assertions.assertNull(InternetDataUtil.parseRegion(null));
        Assertions.assertNull(InternetDataUtil.parseRegion(""));
        Assertions.assertNull(InternetDataUtil.parseRegion("not json"));
    }

    /**
     * 国家名按 language 翻译, 省份和城市保持接口的英文
     */
    @Test
    public void parseRegionWithLanguage() {
        String json = "{\"ip\":\"8.8.8.8\",\"is_bogon\":false,"
                + "\"location\":{\"continent\":\"NA\",\"country\":\"US\",\"country_name\":\"United States\",\"region\":\"California\",\"city\":\"Mountain View\"},"
                + "\"asn\":{\"asn\":15169,\"name\":\"Google LLC\",\"domain\":\"google.com\"}}";
        Assertions.assertEquals("美国|California|Mountain View|Google LLC|0", InternetDataUtil.parseRegion(json, "zh_CN"));
        Assertions.assertEquals("United States|California|Mountain View|Google LLC|0", InternetDataUtil.parseRegion(json, "en_US"));
        Assertions.assertEquals("United States|California|Mountain View|Google LLC|0", InternetDataUtil.parseRegion(json, ""));
    }

    /**
     * 国家代码无效时用接口的英文名
     */
    @Test
    public void localizeCountryFallback() {
        Assertions.assertEquals("中国", InternetDataUtil.localizeCountry("CN", "China", "zh_CN"));
        Assertions.assertEquals("China", InternetDataUtil.localizeCountry("CN", "China", null));
        Assertions.assertEquals("Somewhere", InternetDataUtil.localizeCountry("C1", "Somewhere", "zh_CN"));
    }

}
