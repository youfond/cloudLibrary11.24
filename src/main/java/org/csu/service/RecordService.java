package org.csu.service;

import org.csu.entity.PageResult;
import org.csu.pojo.Record;
import org.csu.pojo.User;

public interface RecordService {
    /**
     * 新增借阅记录
     */
    Integer addRecord(Record record);
    
    /**
     * 查询借阅记录
     */
    PageResult searchRecords(Record record, User user, Integer pageNum, Integer pageSize);
}