# ip2region

-------------------------------------------------------------------------------

[**🌎English Documentation**](README.md)

-------------------------------------------------------------------------------

一款简单高效的归属地插件

如果本插件帮助到你，请帮忙右上角点个Star就对作者很大的支持了～

## 变量支持:

本插件目前注册以下PAPI变量(需:PlaceholderAPI)

| 变量名                      | 显示内容           | 示例           |
|-----------------------------|--------------------|----------------|
| %ip2region_region%          | 总区域             | 中国           |
| %ip2region_national%        | 国家               | 中国           |
| %ip2region_provincial%      | 省                 | 上海           |
| %ip2region_municipal%       | 市                 | 上海市         |
| %ip2region_serviceProvider% | 运营商             | 电信           |
| %ip2region_ip%              | 玩家当前ip(1.0.8+) | 127.0.0.1      |
| %ip2region_district%        | 区县(1.1.0+)       | 松江区(1.1.0+) |

### PAPI特别说明

> 你可以使用如下指令进行查询对应变量的结果

```
/papi parse me %ip2region_region%
```

```
/papi parse me %ip2region_municipal%
```

## 使用指南

### 数据来源

> 本插件目前默认有六种方式获取ip归属地
> 如果你有你的想法或渠道也可以让我添加

1. offline 本地数据源模式(支持ipv4/ipv6 99%数据准确性)
2. [ipPlus360](https://mall.ipplus360.com/) 在线api模式(支持ipv4/ipv6,付费)
3. [ipApi](https://ip-api.com/) 在线api模式(支持ipv4/ipv6,免费但是有分钟请求次数限制)
4. [whois](https://whois.pconline.com.cn/) 在线api模式(支持ipv4/ipv6,免费)
5. [tencent](https://lbs.qq.com/) 腾讯地图在线api模式(需要应用Key和SecretKey)
6. [internetData](https://internetdata.io/) 在线api模式
   (支持ipv4/ipv6,免费,国家和运营商不需要Key,填写可选的Key后可获取省份和城市)
7. [ip2locationIo](https://www.ip2location.io/) 在线api模式
   (支持ipv4/ipv6,免费,国家、省份、城市和AS名称不需要Key,每天1000次查询,填写可选的免费Key后每月50000次)

### 优缺点分析

| 类型            | 费用       | 数据准确度 | 是否需要网络 | 支持网络   | 支持级别(最高) | 返回语言 | 官网                                              |
|-----------------|------------|------------|--------------|------------|----------------|----------|---------------------------------------------------|
| offline         | 免费       | 99%        | 不需         | ipv4和ipv6 | 城市级         | 中文     | [官网](https://github.com/lionsoul2014/ip2region) |
| ipPlus360       | 付费       | 99.999%    | 需           | ipv4和ipv6 | 区县级         | 中文     | [官网](https://mall.ipplus360.com/)               |
| ipApi           | 免费       | 99.9%      | 需           | ipv4和ipv6 | 城市级         | 8种可选  | [官网](https://ip-api.com/)                       |
| whois(1.3.0+)   | 免费       | 99.9%      | 需           | ipv4和ipv6 | 区县级         | 中文     | [官网](https://whois.pconline.com.cn/)            |
| tencent         | 按官方配额 | 以官方为准 | 需           | ipv4       | 区县级         | 中文     | [官网](https://lbs.qq.com/)                       |
| internetData    | 免费       | 以官方为准 | 需           | ipv4和ipv6 | 城市级         | 英文     | [官网](https://internetdata.io/)                  |
| ip2locationIo   | 免费       | 以官方为准 | 需           | ipv4和ipv6 | 城市级         | 英文     | [官网](https://www.ip2location.io/)               |

> ipApi 的语言由 config.yml 的 ipApiLang 控制,可选 en de es pt-BR fr ja zh-CN ru,留空则使用接口默认的 en

### 特别说明

offline 类型从插件 2.0.0+开始不在内置数据需要自己下载后放到plugins/ip2region目录下

百度网盘: [点击前往](https://pan.baidu.com/s/1LgFq_gyxzn4u1JdrKS-iJQ?pwd=tpyf)  
github: [点击前往](https://github.com/lionsoul2014/ip2region)

ipPlus360 如需购买,推荐购买城市级  
[ipv4](https://mall.ipplus360.com/pros/IPVFourGeoAPI)
[ipv6](https://mall.ipplus360.com/pros/IPGeoAPI)

如需区县级别的  
请根据官网的api说明自己在config.yml添加如下配置,其他级别自己修改

```
ipPlus360Ipv4Url: "https://api.ipplus360.com/ip/geo/v1/district/"
ipPlus360Ipv6Url: "https://api.ipplus360.com/ip/geo/v1/ipv6/district/"
```

tencent 模式需要在腾讯地图控制台创建应用，开启 WebServiceAPI 并启用签名校验：

```
dataSource: tencent
tencentAppKey: "应用Key"
tencentAppSecret: "SecretKey"
```

internetData 模式获取国家和运营商(网络名称)不需要Key,详见[服务条款](https://internetdata.io/terms)
和[隐私政策](https://internetdata.io/privacy)  
如需同时获取省份和城市,请到 [InternetData](https://app.internetdata.io/auth/signup) 免费申请Key并添加如下配置:

```
dataSource: internetData
internetDataKey: "你的Key"
```

ip2locationIo 模式获取国家、省份、城市和AS名称不需要Key(每天1000次查询)  
如需提高到每月50000次,请到 [IP2Location.io](https://www.ip2location.io/) 免费申请Key并添加如下配置:

```
dataSource: ip2locationIo
ip2locationIoKey: "你的Key"
```

### 测试说明

offline、ipApi、internetData、ip2locationIo和tencent模式 config.yml中添加 然后重载插件后测试玩家重新登录

```
testIp: 测试IP
```

ipPlus360模式 config.yml中添加 然后重载插件后测试玩家重新登录(同时只能添加一个,俩个都添加默认执行ipv4)

```
testIp4: 测试IP
testIp6: 测试IP
```

## GITHUB自动构建版本下载渠道:

[GITHUB ACTIONS](https://github.com/handy-git/ip2region/actions)

## 使用统计

![](https://bstats.org/signatures/bukkit/ip2region.svg)