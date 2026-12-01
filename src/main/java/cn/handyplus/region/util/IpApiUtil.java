package cn.handyplus.region.util;

import cn.handyplus.lib.constants.BaseConstants;
import cn.handyplus.lib.core.HttpUtil;
import cn.handyplus.lib.core.JsonUtil;
import cn.handyplus.lib.core.StrUtil;
import cn.handyplus.lib.util.MessageUtil;
import cn.handyplus.region.constants.BaseIpConstants;
import cn.handyplus.region.param.IpApiParam;
import org.bukkit.entity.Player;

/**
 * 对接 ip-api.com api
 *
 * @author handy
 * @since 1.1.0
 */
public class IpApiUtil {

    /**
     * 获取地址
     *
     * @param player 玩家
     * @return 国家|0|省份|城市|运营商
     */
    protected static String getPlayerRegion(Player player) {
        String ip = BaseConstants.CONFIG.getString("testIp", IpUtil.getIp(player));
        return getIpRegion(ip);
    }

    /**
     * 获取地址
     *
     * @param ip Ip
     * @return 国家|0|省份|城市|运营商
     * @since 1.1.3
     */
    protected static String getIpRegion(String ip) {
        if (StrUtil.isEmpty(ip)) {
            return null;
        }
        try {
            String url = BaseIpConstants.IP_API_IPV4 + ip;
            String lang = BaseConstants.CONFIG.getString("ipApiLang", "zh-CN");
            if (StrUtil.isNotEmpty(lang)) {
                url = url + "?lang=" + lang;
            }
            String json = HttpUtil.get(url);
            // 未获取到数据
            if (StrUtil.isEmpty(json) || !JsonUtil.isTypeJsonObject(json)) {
                return null;
            }
            IpApiParam ipApiParam = JsonUtil.toBean(json, IpApiParam.class);
            // 转换异常
            if (ipApiParam == null || !BaseIpConstants.SUCCESS.equalsIgnoreCase(ipApiParam.getStatus())) {
                MessageUtil.sendConsoleMessage(ipApiParam != null ? ipApiParam.getMessage() : "null");
                return null;
            }
            return IpUtil.getStr(ipApiParam.getCountry()) + "|" + IpUtil.getStr(ipApiParam.getRegionName()) + "|" + IpUtil.getStr(ipApiParam.getCity()) + "|" + IpUtil.getStr(ipApiParam.getIsp());
        } catch (Exception ignored) {
        }
        return null;
    }

}
