package org.csu.dao;

import org.csu.pojo.Record;
import com.github.pagehelper.Page;
import org.springframework.stereotype.Repository;

@Repository
public interface RecordMapper {
    Integer addRecord(Record record);
    Page<Record> searchRecords(Record record);
}