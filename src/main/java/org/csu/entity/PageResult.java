package org.csu.entity;

import java.util.List;

/**
 * 分页结果封装类
 */
public class PageResult<T> {
    
    // 总记录数
    private Long total;
    
    // 当前页数据列表
    private List<T> rows;
    
    // 当前页码
    private Integer pageNum;
    
    // 每页记录数
    private Integer pageSize;
    
    // 总页数
    private Integer totalPages;
    
    // 是否有上一页
    private Boolean hasPrevious;
    
    // 是否有下一页
    private Boolean hasNext;
    
    // 导航页码（如：[1,2,3,4,5]）
    private List<Integer> navigatePageNums;

    // 默认构造函数
    public PageResult() {
    }

    // 使用总记录数和数据列表构造
    public PageResult(Long total, List<T> rows) {
        this.total = total;
        this.rows = rows;
    }

    // 完整构造函数
    public PageResult(Long total, List<T> rows, Integer pageNum, Integer pageSize) {
        this.total = total;
        this.rows = rows;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        
        // 计算总页数
        if (total != null && pageSize != null && pageSize > 0) {
            this.totalPages = (int) Math.ceil((double) total / pageSize);
        }
        
        // 计算是否有上一页/下一页
        if (pageNum != null && totalPages != null) {
            this.hasPrevious = pageNum > 1;
            this.hasNext = pageNum < totalPages;
        }
        
        // 计算导航页码（这里简化处理，显示当前页前后各2页）
        if (pageNum != null && totalPages != null) {
            calcNavigatePageNums();
        }
    }

    /**
     * 计算导航页码
     */
    private void calcNavigatePageNums() {
        // 这里实现一个简单的导航页码计算
        // 显示当前页前后各2页，总共最多5个页码
        int startNum = Math.max(1, pageNum - 2);
        int endNum = Math.min(totalPages, pageNum + 2);
        
        this.navigatePageNums = new java.util.ArrayList<>();
        for (int i = startNum; i <= endNum; i++) {
            navigatePageNums.add(i);
        }
    }

    // Getter和Setter方法
    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

    public List<T> getRows() {
        return rows;
    }

    public void setRows(List<T> rows) {
        this.rows = rows;
    }

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Boolean getHasPrevious() {
        return hasPrevious;
    }

    public void setHasPrevious(Boolean hasPrevious) {
        this.hasPrevious = hasPrevious;
    }

    public Boolean getHasNext() {
        return hasNext;
    }

    public void setHasNext(Boolean hasNext) {
        this.hasNext = hasNext;
    }

    public List<Integer> getNavigatePageNums() {
        return navigatePageNums;
    }

    public void setNavigatePageNums(List<Integer> navigatePageNums) {
        this.navigatePageNums = navigatePageNums;
    }

    @Override
    public String toString() {
        return "PageResult{" +
                "total=" + total +
                ", rows=" + rows +
                ", pageNum=" + pageNum +
                ", pageSize=" + pageSize +
                ", totalPages=" + totalPages +
                ", hasPrevious=" + hasPrevious +
                ", hasNext=" + hasNext +
                ", navigatePageNums=" + navigatePageNums +
                '}';
    }
}