package org.csu.dao;

import org.apache.ibatis.annotations.*;
import org.csu.pojo.Record;
import com.github.pagehelper.Page;
import org.springframework.stereotype.Repository;

@Repository
public interface RecordMapper {
    
    /**
     * 新增借阅记录
     * @param record 借阅记录对象
     * @return 影响的行数
     */
    @Insert("INSERT INTO record(record_id, record_bookname, record_bookisbn, " +
            "record_borrower, record_borrowtime, record_remandtime) " +
            "VALUES(#{id}, #{bookname}, #{bookisbn}, #{borrower}, #{borrowTime}, #{remandTime})")
    Integer addRecord(Record record);

    /**
     * 条件查询借阅记录
     * @param record 查询条件
     * @return 分页借阅记录列表
     */
    @Select({"<script>",
        "SELECT * FROM record WHERE 1=1",
        "<if test=\"borrower != null\"> AND record_borrower = #{borrower}</if>",
        "<if test=\"bookname != null\"> AND record_bookname LIKE CONCAT('%',#{bookname},'%')</if>",
        "ORDER BY record_borrowtime DESC",
        "</script>"})
    @Results(id = "recordMap", value = {
        @Result(property = "id", column = "record_id"),
        @Result(property = "bookname", column = "record_bookname"),
        @Result(property = "bookisbn", column = "record_bookisbn"),
        @Result(property = "borrower", column = "record_borrower"),
        @Result(property = "borrowTime", column = "record_borrowtime"),
        @Result(property = "remandTime", column = "record_remandtime")
    })
    Page<Record> searchRecords(Record record);
}