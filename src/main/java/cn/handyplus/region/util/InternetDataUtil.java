package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import cn.handyplus.lib.core.HttpUtil;
import cn.handyplus.lib.core.JsonUtil;
import cn.handyplus.lib.core.StrUtil;
import cn.handyplus.lib.util.MessageUtil;
import cn.handyplus.region.constants.BaseIpConstants;
import cn.handyplus.region.param.InternetDataParam;
import org.bukkit.entity.Player;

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
            return parseRegion(HttpUtil.get(url));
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
        String country = StrUtil.isNotEmpty(location.getCountryName()) ? location.getCountryName() : location.getCountry();
        String isp = param.getAsn() != null ? param.getAsn().getName() : null;
        return IpUtil.getStr(country) + "|" + IpUtil.getStr(location.getRegion()) + "|" + IpUtil.getStr(location.getCity()) + "|" + IpUtil.getStr(isp) + "|0";
    }

}
