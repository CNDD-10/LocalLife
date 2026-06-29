package com.locallife.service.impl;

import com.locallife.dto.Result;
import com.locallife.entity.ShopType;
import com.locallife.mapper.ShopTypeMapper;
import com.locallife.service.IShopTypeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 */
@Service
public class ShopTypeServiceImpl extends ServiceImpl<ShopTypeMapper, ShopType> implements IShopTypeService {

    @Override
    public Result queryTypeList() {
        List<ShopType> typeList = query().orderByAsc("sort").list();
        return Result.ok(typeList);
    }
}
