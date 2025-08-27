package com.gitee.bran.gulimall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gitee.bran.common.utils.PageUtils;
import com.gitee.bran.gulimall.member.entity.MemberReceiveAddressEntity;

import java.util.Map;

/**
 * 会员收货地址
 *
 * @author bran
 * @email 1139730489@qq.com
 * @date 2025-08-26 11:13:13
 */
public interface MemberReceiveAddressService extends IService<MemberReceiveAddressEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

