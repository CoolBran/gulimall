package com.gitee.bran.gulimall.product.service.impl;

import com.gitee.bran.common.to.es.SkuEsModel;
import com.gitee.bran.gulimall.product.entity.*;
import com.gitee.bran.gulimall.product.service.BrandService;
import com.gitee.bran.gulimall.product.service.CategoryService;
import com.gitee.bran.gulimall.product.service.ProductAttrValueService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.gitee.bran.common.utils.PageUtils;
import com.gitee.bran.common.utils.Query;

import com.gitee.bran.gulimall.product.dao.SpuInfoDao;
import com.gitee.bran.gulimall.product.service.SpuInfoService;


@Service("spuInfoService")
public class SpuInfoServiceImpl extends ServiceImpl<SpuInfoDao, SpuInfoEntity> implements SpuInfoService {

    private final SkuInfoServiceImpl skuInfoService;

    @Autowired
    ProductAttrValueService attrValueService;

    @Autowired
    BrandService brandService;

    @Autowired
    CategoryService categoryService;

    public SpuInfoServiceImpl(SkuInfoServiceImpl skuInfoService) {
        this.skuInfoService = skuInfoService;
    }

    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        IPage<SpuInfoEntity> page = this.page(
                new Query<SpuInfoEntity>().getPage(params),
                new QueryWrapper<SpuInfoEntity>()
        );

        return new PageUtils(page);
    }

    @Override
    public void up(Long spuId) {


        List<SkuInfoEntity> skus = skuInfoService.getSkusBySpuId(spuId);

        //TODO: 4、查询相关的spu属性，在stream外查询一次
//        List<ProductAttrValueService> baseAttrs = attrValueService.;

        List<SkuEsModel> upProducts = skus.stream().map(sku -> {
            SkuEsModel esModel = new SkuEsModel();
            BeanUtils.copyProperties(sku, esModel);
            esModel.setSkuPrice(sku.getPrice());
            esModel.setSkuImg(sku.getSkuDefaultImg());

            //TODO: 1、feign接口查询库存系统(Ware

            //TODO: 2、热度评分

            //TODO：3、查询品牌和分类的名字
            BrandEntity brand = brandService.getById(sku.getBrandId());
            esModel.setBrandName(brand.getName());
            esModel.setBrandImg(brand.getLogo());

            //getCatelogId
            CategoryEntity category = categoryService.getById(esModel.getCatalogId());
            esModel.setCatalogName(category.getName());


            return esModel;
        }).collect(Collectors.toList());

        //TODO:5、将数据发送es保存，search服务

    }

}