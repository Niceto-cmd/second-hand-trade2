package com.ctgu.jiujiu_usedcar.service;

import com.ctgu.jiujiu_usedcar.entity.Goods;
import com.ctgu.jiujiu_usedcar.util.PageUtil;

/**
 * 商品服务接口
 */
public interface GoodsService {
    
    /**
     * 按状态分页查询商品
     * @param state 商品状态
     * @param currentPage 当前页码
     * @param pageSize 每页大小
     * @return 分页对象
     */
    PageUtil<Goods> findAllByStateWithPagination(Integer state, Integer currentPage, Integer pageSize);
    
    /**
     * 按状态和发布者分页查询商品
     * @param state 商品状态
     * @param owner 发布者手机号
     * @param currentPage 当前页码
     * @param pageSize 每页大小
     * @return 分页对象
     */
    PageUtil<Goods> findByStateAndOwnerWithPagination(Integer state, String owner, Integer currentPage, Integer pageSize);
}