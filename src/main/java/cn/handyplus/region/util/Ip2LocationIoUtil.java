package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import cn.handyplus.lib.core.HttpUtil;
import cn.handyplus.lib.core.JsonUtil;
import cn.handyplus.lib.core.StrUtil;
import cn.handyplus.lib.util.MessageUtil;
import cn.handyplus.region.constants.BaseIpConstants;
import cn.handyplus.region.param.Ip2LocationIoParam;
import org.bukkit.entity.Player;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/**
 * 对接 IP2Location.io api
 * <a href="https://www.ip2location.io">IP2Location.io</a>
 *
 * @since 2.4.3
 */
public class Ip2LocationIoUtil {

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
     * 获取地址, 不需要 Key 即可获取国家、省份、城市, 运营商为 AS 名称
     *
     * @param ip Ip
     * @return 国家|省份|城市|运营商|0
     */
    protected static String getIpRegion(String ip) {
        if (StrUtil.isEmpty(ip)) {
            return null;
        }
        try {
            String url = BaseIpConstants.IP2LOCATION_IO_API + encode(ip);
            String key = BaseConstants.CONFIG.getString("ip2locationIoKey", "");
            if (StrUtil.isNotEmpty(key)) {
                url = url + "&key=" + encode(key);
            }
            return parseRegion(HttpUtil.get(url));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * 解析 IP2Location.io 响应
     *
     * @param json 响应 JSON
     * @return 国家|省份|城市|运营商|0
     */
    protected static String parseRegion(String json) {
        // 未获取到数据
        if (StrUtil.isEmpty(json)) {
            return null;
        }
        // 接口返回的是格式化 JSON, 首尾可能带空白或换行
        json = json.trim();
        if (!JsonUtil.isTypeJsonObject(json)) {
            return null;
        }
        Ip2LocationIoParam param = JsonUtil.toBean(json, Ip2LocationIoParam.class);
        // 转换异常
        if (param == null) {
            return null;
        }
        // 接口返回错误, 例如 Key 无效或超出每日额度
        if (param.getError() != null) {
            MessageUtil.sendConsoleMessage(param.getError().getErrorMessage());
            return null;
        }
        // 内网或保留地址, 接口返回 200 但各字段为 null
        if (StrUtil.isEmpty(param.getCountryCode()) && StrUtil.isEmpty(param.getCountryName())) {
            return "0|" + BaseIpConstants.LOCAL + "|" + BaseIpConstants.LOCAL + "|0|0";
        }
        String country = StrUtil.isNotEmpty(param.getCountryName()) ? param.getCountryName() : param.getCountryCode();
        return IpUtil.getStr(country) + "|" + IpUtil.getStr(param.getRegionName()) + "|" + IpUtil.getStr(param.getCityName()) + "|" + IpUtil.getStr(param.getAs()) + "|0";
    }

    /**
     * URL 编码
     *
     * @param value 原始值
     * @return 编码后的值
     */
    private static String encode(String value) throws UnsupportedEncodingException {
        return URLEncoder.encode(value, "UTF-8");
    }

}
