package com.gitee.bran.gulimall.product;

import com.gitee.bran.gulimall.product.entity.BrandEntity;
import com.gitee.bran.gulimall.product.service.BrandService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class GulimallProductApplicationTests {

    @Autowired
    BrandService brandService;

    @Test
    public void contextLoads() {
        BrandEntity brandEntity = new BrandEntity();
        brandEntity.setName("华为22");
        brandService.save(brandEntity);
        System.out.println("保存成功zzzzzzzzzzzzz");
    }

}
