package com.gitee.bran.gulimall.product;

import com.gitee.bran.gulimall.product.entity.BrandEntity;
import com.gitee.bran.gulimall.product.service.BrandService;
import com.gitee.bran.gulimall.product.service.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@Slf4j
@SpringBootTest
class GulimallProductApplicationTests {

    @Autowired
    BrandService brandService;

    @Autowired
    CategoryService categoryService;

    @Test
    public void testFindPath() {
        Long[] catelogPath = categoryService.findCatelogPath(225L);
        log.info("完整路径{}",catelogPath);
    }

    @Test
    public void contextLoads() {
        BrandEntity brandEntity = new BrandEntity();
        brandEntity.setName("华为22");
        brandService.save(brandEntity);
        System.out.println("保存成功zzzzzzzzzzzzz");
    }

}
