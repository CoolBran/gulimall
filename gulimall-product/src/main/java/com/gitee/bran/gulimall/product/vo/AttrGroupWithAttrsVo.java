package com.gitee.bran.gulimall.product.vo;

import com.gitee.bran.gulimall.product.entity.AttrEntity;
import com.gitee.bran.gulimall.product.entity.AttrGroupEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class AttrGroupWithAttrsVo extends AttrGroupEntity {
    private List<AttrEntity> attrs;
}
