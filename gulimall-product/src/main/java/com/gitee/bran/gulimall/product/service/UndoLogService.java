package com.gitee.bran.gulimall.product.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.gitee.bran.common.utils.PageUtils;
import com.gitee.bran.gulimall.product.entity.UndoLogEntity;

import java.util.Map;

/**
 * 
 *
 * @author bran
 * @email sunlightcs@gmail.com
 * @date 2025-08-22 10:46:09
 */
public interface UndoLogService extends IService<UndoLogEntity> {

    PageUtils queryPage(Map<String, Object> params);
}

