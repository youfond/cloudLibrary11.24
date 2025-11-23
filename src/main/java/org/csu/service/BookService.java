package org.csu.service;

import org.csu.pojo.Book;
import org.csu.pojo.User;
import org.csu.entity.PageResult;

public interface BookService {
    /**
     * 查询最新上架的图书
     */
    PageResult selectNewBooks(Integer pageNum, Integer pageSize);
    
    /**
     * 根据ID查询图书
     */
    Book findById(String id);
    
    /**
     * 借阅图书
     */
    Integer borrowBook(Book book);
    
    /**
     * 条件查询图书
     */
    PageResult search(Book book, Integer pageNum, Integer pageSize);
    
    /**
     * 新增图书
     */
    Integer addBook(Book book);
    
    /**
     * 编辑图书
     */
    Integer editBook(Book book);
    
    /**
     * 查询当前借阅的图书
     */
    PageResult searchBorrowed(Book book, User user, Integer pageNum, Integer pageSize);
    
    /**
     * 归还图书
     */
    boolean returnBook(String id, User user);
    
    /**
     * 归还确认
     */
    Integer returnConfirm(String id);
}