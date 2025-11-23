package org.csu.dao;

import org.apache.ibatis.annotations.*;
import org.csu.pojo.Book;
import com.github.pagehelper.Page;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookMapper {
    
    /**
     * 查询最新上架的图书
     * @return 图书列表
     */
    @Select("SELECT * FROM book WHERE status != '3' ORDER BY upload_time DESC LIMIT 5")
    @Results(id = "bookMap", value = {
        @Result(property = "id", column = "book_id"),
        @Result(property = "name", column = "book_name"),
        @Result(property = "isbn", column = "book_isbn"),
        @Result(property = "press", column = "book_press"),
        @Result(property = "author", column = "book_author"),
        @Result(property = "pagination", column = "book_pagination"),
        @Result(property = "price", column = "book_price"),
        @Result(property = "uploadTime", column = "book_uploadtime"),
        @Result(property = "status", column = "book_status"),
        @Result(property = "borrower", column = "book_borrower"),
        @Result(property = "borrowTime", column = "book_borrowtime"),
        @Result(property = "returnTime", column = "book_returntime")
    })
    List<Book> selectNewBooks();

    /**
     * 根据ID查询图书信息
     * @param id 图书ID
     * @return 图书信息
     */
    @Select("SELECT * FROM book WHERE book_id = #{id}")
    @ResultMap("bookMap")
    Book findById(String id);

    /**
     * 编辑图书信息
     * @param book 图书对象
     * @return 影响的行数
     */
    @Update({"<script>",
        "UPDATE book SET",
        "<if test='name != null'>book_name = #{name},</if>",
        "<if test='isbn != null'>book_isbn = #{isbn},</if>",
        "<if test='press != null'>book_press = #{press},</if>",
        "<if test='author != null'>book_author = #{author},</if>",
        "<if test='pagination != null'>book_pagination = #{pagination},</if>",
        "<if test='price != null'>book_price = #{price},</if>",
        "<if test='status != null'>book_status = #{status},</if>",
        "<if test='borrower != null'>book_borrower = #{borrower},</if>",
        "<if test='borrowTime != null'>book_borrowtime = #{borrowTime},</if>",
        "<if test='returnTime != null'>book_returntime = #{returnTime}</if>",
        "WHERE book_id = #{id}",
        "</script>"})
    Integer editBook(Book book);

    /**
     * 条件查询图书
     * @param book 查询条件
     * @return 分页图书列表
     */
    @Select({"<script>",
        "SELECT * FROM book WHERE book_status != '3'",
        "<if test=\"name != null\"> AND book_name LIKE CONCAT('%',#{name},'%')</if>",
        "<if test=\"press != null\"> AND book_press LIKE CONCAT('%', #{press},'%')</if>",
        "<if test=\"author != null\"> AND book_author LIKE CONCAT('%', #{author},'%')</if>",
        "ORDER BY book_status",
        "</script>"})
    @ResultMap("bookMap")
    Page<Book> searchBooks(Book book);

    /**
     * 新增图书
     * @param book 图书对象
     * @return 影响的行数
     */
    @Insert("INSERT INTO book(book_id, book_name, book_isbn, book_press, book_author, " +
            "book_pagination, book_price, book_uploadtime, book_status, book_borrower, " +
            "book_borrowtime, book_returntime) " +
            "VALUES(#{id}, #{name}, #{isbn}, #{press}, #{author}, #{pagination}, " +
            "#{price}, #{uploadTime}, #{status}, #{borrower}, #{borrowTime}, #{returnTime})")
    Integer addBook(Book book);

    /**
     * 查询当前用户借阅的图书
     * @param book 查询条件
     * @return 分页图书列表
     */
    @Select({"<script>",
        "SELECT * FROM book WHERE book_status IN ('1', '2')",
        "<if test=\"borrower != null\"> AND book_borrower = #{borrower}</if>",
        "<if test=\"name != null\"> AND book_name LIKE CONCAT('%',#{name},'%')</if>",
        "</script>"})
    @ResultMap("bookMap")
    Page<Book> selectMyBorrowed(Book book);

    /**
     * 查询所有待确认归还的图书
     * @param book 查询条件
     * @return 分页图书列表
     */
    @Select({"<script>",
        "SELECT * FROM book WHERE book_status = '2'",
        "<if test=\"name != null\"> AND book_name LIKE CONCAT('%',#{name},'%')</if>",
        "</script>"})
    @ResultMap("bookMap")
    Page<Book> selectBorrowed(Book book);
}