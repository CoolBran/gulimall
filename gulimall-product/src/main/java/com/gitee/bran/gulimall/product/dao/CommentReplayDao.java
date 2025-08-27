package com.gitee.bran.gulimall.product.dao;

import com.gitee.bran.gulimall.product.entity.CommentReplayEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * 商品评价回复关系
 * 
 * @author bran
 * @email sunlightcs@gmail.com
 * @date 2025-08-22 10:46:09
 */
@Mapper
public interface CommentReplayDao extends BaseMapper<CommentReplayEntity> {
	
}
