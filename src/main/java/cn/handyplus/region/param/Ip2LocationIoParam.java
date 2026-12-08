package cn.handyplus.region.param;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

/**
 * IP2Location.io
 * <a href="https://www.ip2location.io">IP2Location.io</a>
 *
 * @since 2.4.3
 */
@Data
public class Ip2LocationIoParam {

    /**
     * 错误信息, 请求失败时返回
     */
    private Error error;

    /**
     * 国家代码, 例如 "US"
     */
    @SerializedName("country_code")
    private String countryCode;

    /**
     * 国家名称, 例如 "United States of America"
     */
    @SerializedName("country_name")
    private String countryName;

    /**
     * 省份
     */
    @SerializedName("region_name")
    private String regionName;

    /**
     * 城市
     */
    @SerializedName("city_name")
    private String cityName;

    /**
     * 网络名称, 例如 "Google LLC"
     */
    private String as;

    /**
     * 错误信息
     */
    @Data
    public static class Error {
        /**
         * 错误代码
         */
        @SerializedName("error_code")
        private Integer errorCode;

        /**
         * 错误描述
         */
        @SerializedName("error_message")
        private String errorMessage;
    }

}
