package com.gitee.bran.gulimall.order.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gitee.bran.common.utils.PageUtils;
import com.gitee.bran.gulimall.order.entity.UndoLogEntity;

import java.util.Map;

/**
 * 
 *
 * @author bran
 * @email 1139730489@qq.com
 * @date 2025-08-27 11:10:33
 */
public interface UndoLogService extends IService<UndoLogEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

