package org.csu.dao;

import org.csu.pojo.Book;
import com.github.pagehelper.Page;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookMapper {
    List<Book> selectNewBooks();
    Book findById(String id);
    Integer editBook(Book book);
    Page<Book> searchBooks(Book book);
    Integer addBook(Book book);
    Page<Book> selectMyBorrowed(Book book);
    Page<Book> selectBorrowed(Book book);
}