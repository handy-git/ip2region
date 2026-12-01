package cn.handyplus.region.param;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

/**
 * InternetData
 * <a href="https://internetdata.io">InternetData</a>
 *
 * @since 2.4.2
 */
@Data
public class InternetDataParam {

    /**
     * 错误信息, 请求失败时返回
     */
    private String error;

    /**
     * 是否内网IP
     */
    @SerializedName("is_bogon")
    private boolean bogon;

    /**
     * 位置信息
     */
    private Location location;

    /**
     * 网络信息
     */
    private Asn asn;

    /**
     * 位置信息
     */
    @Data
    public static class Location {
        /**
         * 国家代码, 例如 "CN"
         */
        private String country;

        /**
         * 国家名称, 例如 "China"
         */
        @SerializedName("country_name")
        private String countryName;

        /**
         * 省份, 需要填写 API Key
         */
        private String region;

        /**
         * 城市, 需要填写 API Key
         */
        private String city;
    }

    /**
     * 网络信息
     */
    @Data
    public static class Asn {
        /**
         * 网络名称, 例如 "Google LLC"
         */
        private String name;
    }

}
