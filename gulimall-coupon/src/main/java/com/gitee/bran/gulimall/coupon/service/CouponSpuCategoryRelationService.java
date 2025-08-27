package com.gitee.bran.gulimall.coupon.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gitee.bran.common.utils.PageUtils;
import com.gitee.bran.gulimall.coupon.entity.CouponSpuCategoryRelationEntity;

import java.util.Map;

/**
 * 优惠券分类关联
 *
 * @author bran
 * @email 1139730489@qq.com
 * @date 2025-08-26 11:01:47
 */
public interface CouponSpuCategoryRelationService extends IService<CouponSpuCategoryRelationEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

