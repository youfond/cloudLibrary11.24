package org.csu.pojo;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Record POJO Test
 */
public class RecordTest {

    @Test
    public void testRecordCreation() {
        Record record = new Record();
        record.setId(1);
        record.setBookname("Java Programming");
        record.setBookisbn("978-0-123456-78-9");
        record.setBorrower("Test User");
        record.setBorrowTime("2024-01-15");
        record.setRemandTime("2024-02-15");
        
        assertEquals(Integer.valueOf(1), record.getId());
        assertEquals("Java Programming", record.getBookname());
        assertEquals("978-0-123456-78-9", record.getBookisbn());
        assertEquals("Test User", record.getBorrower());
        assertEquals("2024-01-15", record.getBorrowTime());
        assertEquals("2024-02-15", record.getRemandTime());
    }
    
    @Test
    public void testRecordConstructor() {
        Record record = new Record(1, "Test Book", "123-456", "Test User", "2024-01-01", "2024-02-01");
        
        assertEquals(Integer.valueOf(1), record.getId());
        assertEquals("Test Book", record.getBookname());
        assertEquals("123-456", record.getBookisbn());
        assertEquals("Test User", record.getBorrower());
        assertEquals("2024-01-01", record.getBorrowTime());
        assertEquals("2024-02-01", record.getRemandTime());
    }
    
    @Test
    public void testRecordToString() {
        Record record = new Record();
        record.setId(1);
        record.setBookname("Test Book");
        String str = record.toString();
        
        assertTrue(str.contains("id=1"));
        assertTrue(str.contains("bookname='Test Book'"));
    }
}
