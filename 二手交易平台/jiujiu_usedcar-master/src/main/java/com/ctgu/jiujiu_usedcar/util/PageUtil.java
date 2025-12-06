package com.ctgu.jiujiu_usedcar.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 分页工具类
 * @param <T> 泛型参数，表示分页数据的类型
 */
public class PageUtil<T> {
    private Integer currentPage;  // 当前页码
    private Integer pageSize;     // 每页显示数量
    private Integer totalCount;   // 总数据量
    private Integer totalPage;    // 总页数
    private List<T> list;         // 当前页的数据列表

    /**
     * 构造函数
     * @param currentPage 当前页码
     * @param pageSize 每页显示数量
     * @param totalCount 总数据量
     */
    public PageUtil(Integer currentPage, Integer pageSize, Integer totalCount) {
        this.currentPage = currentPage > 0 ? currentPage : 1;
        this.pageSize = pageSize > 0 ? pageSize : 10;
        this.totalCount = totalCount >= 0 ? totalCount : 0;
        // 计算总页数
        this.totalPage = (this.totalCount + this.pageSize - 1) / this.pageSize;
        this.list = new ArrayList<>();
    }

    /**
     * 获取起始索引
     * @return 起始索引
     */
    public int getStartIndex() {
        return (this.currentPage - 1) * this.pageSize;
    }

    /**
     * 获取结束索引（不包含）
     * @return 结束索引
     */
    public int getEndIndex() {
        return this.currentPage * this.pageSize;
    }

    /**
     * 是否有上一页
     * @return 有上一页返回true，否则返回false
     */
    public boolean hasPrevious() {
        return this.currentPage > 1;
    }

    /**
     * 是否有下一页
     * @return 有下一页返回true，否则返回false
     */
    public boolean hasNext() {
        return this.currentPage < this.totalPage;
    }

    // getter和setter方法
    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        // 重新计算总页数
        this.totalPage = (this.totalCount + this.pageSize - 1) / this.pageSize;
    }

    public Integer getTotalPage() {
        return totalPage;
    }

    public void setTotalPage(Integer totalPage) {
        this.totalPage = totalPage;
    }

    public List<T> getList() {
        return list;
    }

    public void setList(List<T> list) {
        this.list = list != null ? list : Collections.emptyList();
    }
}