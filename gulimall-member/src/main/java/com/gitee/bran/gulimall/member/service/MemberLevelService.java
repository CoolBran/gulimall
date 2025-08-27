package com.gitee.bran.gulimall.member.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gitee.bran.common.utils.PageUtils;
import com.gitee.bran.gulimall.member.entity.MemberLevelEntity;

import java.util.Map;

/**
 * 会员等级
 *
 * @author bran
 * @email 1139730489@qq.com
 * @date 2025-08-26 11:13:13
 */
public interface MemberLevelService extends IService<MemberLevelEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

