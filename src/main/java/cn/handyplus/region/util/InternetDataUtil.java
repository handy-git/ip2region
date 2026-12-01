package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import cn.handyplus.lib.core.HttpUtil;
import cn.handyplus.lib.core.JsonUtil;
import cn.handyplus.lib.core.StrUtil;
import cn.handyplus.lib.util.MessageUtil;
import cn.handyplus.region.constants.BaseIpConstants;
import cn.handyplus.region.param.InternetDataParam;
import org.bukkit.entity.Player;

import java.util.IllformedLocaleException;
import java.util.Locale;

/**
 * 对接 InternetData api
 * <a href="https://internetdata.io">InternetData</a>
 *
 * @since 2.4.2
 */
public class InternetDataUtil {

    /**
     * 获取地址
     *
     * @param player 玩家
     * @return 国家|省份|城市|运营商|0
     */
    protected static String getPlayerRegion(Player player) {
        String ip = BaseConstants.CONFIG.getString("testIp", IpUtil.getIp(player));
        return getIpRegion(ip);
    }

    /**
     * 获取地址, 未填写 internetDataKey 时只有国家和运营商, 省份和城市为 0
     *
     * @param ip Ip
     * @return 国家|省份|城市|运营商|0
     */
    protected static String getIpRegion(String ip) {
        if (StrUtil.isEmpty(ip)) {
            return null;
        }
        try {
            String url = BaseIpConstants.INTERNET_DATA_API + ip;
            String key = BaseConstants.CONFIG.getString("internetDataKey", "");
            if (StrUtil.isNotEmpty(key)) {
                url = url + "?apikey=" + key;
            }
            return parseRegion(HttpUtil.get(url), BaseConstants.CONFIG.getString("language", ""));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * 解析 InternetData 响应
     *
     * @param json 响应 JSON
     * @return 国家|省份|城市|运营商|0
     */
    protected static String parseRegion(String json) {
        return parseRegion(json, null);
    }

    /**
     * 解析 InternetData 响应, 国家名按 language 翻译
     *
     * @param json     响应 JSON
     * @param language config.yml 的 language, 例如 zh_CN
     * @return 国家|省份|城市|运营商|0
     */
    protected static String parseRegion(String json, String language) {
        // 未获取到数据
        if (StrUtil.isEmpty(json)) {
            return null;
        }
        // 接口返回的是格式化 JSON, 首尾可能带空白或换行
        json = json.trim();
        if (!JsonUtil.isTypeJsonObject(json)) {
            return null;
        }
        InternetDataParam param = JsonUtil.toBean(json, InternetDataParam.class);
        // 转换异常
        if (param == null || StrUtil.isNotEmpty(param.getError())) {
            MessageUtil.sendConsoleMessage(param != null ? param.getError() : "null");
            return null;
        }
        // 内网IP
        if (param.isBogon()) {
            return "0|" + BaseIpConstants.LOCAL + "|" + BaseIpConstants.LOCAL + "|0|0";
        }
        InternetDataParam.Location location = param.getLocation();
        if (location == null) {
            return null;
        }
        String country = localizeCountry(location.getCountry(), location.getCountryName(), language);
        String isp = param.getAsn() != null ? param.getAsn().getName() : null;
        return IpUtil.getStr(country) + "|" + IpUtil.getStr(location.getRegion()) + "|" + IpUtil.getStr(location.getCity()) + "|" + IpUtil.getStr(isp) + "|0";
    }

    /**
     * 接口只返回英文, 国家名用 JDK 按 language 翻译 (zh_CN 为 中国), 省份和城市保持英文
     *
     * @param code     国家代码, 例如 CN
     * @param name     接口返回的英文国家名
     * @param language config.yml 的 language, 例如 zh_CN
     * @return 国家名
     */
    protected static String localizeCountry(String code, String name, String language) {
        String fallback = StrUtil.isNotEmpty(name) ? name : code;
        if (StrUtil.isEmpty(code) || StrUtil.isEmpty(language)) {
            return fallback;
        }
        try {
            Locale locale = Locale.forLanguageTag(language.replace('_', '-'));
            String localized = new Locale.Builder().setRegion(code).build().getDisplayCountry(locale);
            return StrUtil.isEmpty(localized) || localized.equalsIgnoreCase(code) ? fallback : localized;
        } catch (IllformedLocaleException e) {
            return fallback;
        }
    }

}
