package com.ctgu.jiujiu_usedcar.service.impl;

import com.ctgu.jiujiu_usedcar.dao.GoodsDao;
import com.ctgu.jiujiu_usedcar.entity.Goods;
import com.ctgu.jiujiu_usedcar.service.GoodsService;
import com.ctgu.jiujiu_usedcar.util.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 商品服务实现类
 */
@Service
public class GoodsServiceImpl implements GoodsService {
    
    @Autowired
    private GoodsDao goodsDao;
    
    /**
     * 按状态分页查询商品
     */
    @Override
    public PageUtil<Goods> findAllByStateWithPagination(Integer state, Integer currentPage, Integer pageSize) {
        // 查询该状态下的所有商品（计算总数）
        List<Goods> allList = goodsDao.findAllByState(state);
        Integer totalCount = allList.size();

        // 初始化分页工具
        PageUtil<Goods> pageUtil = new PageUtil<>(currentPage, pageSize, totalCount);

        // 计算分页数据
        int startIndex = pageUtil.getStartIndex();
        int endIndex = Math.min(pageUtil.getEndIndex(), totalCount);

        List<Goods> pageList = startIndex < endIndex ? allList.subList(startIndex, endIndex) : Collections.emptyList();
        pageUtil.setList(pageList);
        return pageUtil;
    }
    
    /**
     * 按状态和发布者分页查询商品
     */
    @Override
    public PageUtil<Goods> findByStateAndOwnerWithPagination(Integer state, String owner, Integer currentPage, Integer pageSize) {
        // 查询该用户该状态下的所有商品（计算总数）
        List<Goods> allList = goodsDao.findAllByStateAndOwner(state, owner);
        Integer totalCount = allList.size();

        // 初始化分页工具
        PageUtil<Goods> pageUtil = new PageUtil<>(currentPage, pageSize, totalCount);

        // 计算分页数据
        int startIndex = pageUtil.getStartIndex();
        int endIndex = Math.min(pageUtil.getEndIndex(), totalCount);

        List<Goods> pageList = startIndex < endIndex ? allList.subList(startIndex, endIndex) : Collections.emptyList();
        pageUtil.setList(pageList);
        return pageUtil;
    }
}