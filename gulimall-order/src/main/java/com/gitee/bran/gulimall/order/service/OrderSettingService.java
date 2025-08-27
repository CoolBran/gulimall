package com.gitee.bran.gulimall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gitee.bran.common.utils.PageUtils;
import com.gitee.bran.gulimall.order.entity.OrderSettingEntity;

import java.util.Map;

/**
 * 订单配置信息
 *
 * @author bran
 * @email 1139730489@qq.com
 * @date 2025-08-27 11:10:33
 */
public interface OrderSettingService extends IService<OrderSettingEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

