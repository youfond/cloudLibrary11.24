package org.csu.pojo;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Book POJO Test
 */
public class BookTest {

    @Test
    public void testBookCreation() {
        Book book = new Book();
        book.setId(1);
        book.setName("Java Programming");
        book.setIsbn("978-0-123456-78-9");
        book.setPress("O'Reilly");
        book.setAuthor("John Doe");
        book.setPagination(500);
        book.setPrice(59.99);
        book.setUploadTime("2024-01-01");
        book.setStatus("0");
        
        assertEquals(Integer.valueOf(1), book.getId());
        assertEquals("Java Programming", book.getName());
        assertEquals("978-0-123456-78-9", book.getIsbn());
        assertEquals("O'Reilly", book.getPress());
        assertEquals("John Doe", book.getAuthor());
        assertEquals(Integer.valueOf(500), book.getPagination());
        assertEquals(Double.valueOf(59.99), book.getPrice());
        assertEquals("2024-01-01", book.getUploadTime());
        assertEquals("0", book.getStatus());
    }
    
    @Test
    public void testBookConstructor() {
        Book book = new Book(1, "Test Book", "123-456", "Test Press", "Test Author",
                300, 29.99, "2024-01-01", "0", null, null, null);
        
        assertEquals(Integer.valueOf(1), book.getId());
        assertEquals("Test Book", book.getName());
        assertEquals("123-456", book.getIsbn());
        assertEquals("Test Press", book.getPress());
        assertEquals("Test Author", book.getAuthor());
        assertEquals(Integer.valueOf(300), book.getPagination());
        assertEquals(Double.valueOf(29.99), book.getPrice());
        assertEquals("0", book.getStatus());
    }
    
    @Test
    public void testBookBorrowing() {
        Book book = new Book();
        book.setId(1);
        book.setName("Test Book");
        book.setStatus("0");
        
        // Simulate borrowing
        book.setBorrower("Test User");
        book.setBorrowTime("2024-01-15");
        book.setReturnTime("2024-02-15");
        book.setStatus("1");
        
        assertEquals("Test User", book.getBorrower());
        assertEquals("2024-01-15", book.getBorrowTime());
        assertEquals("2024-02-15", book.getReturnTime());
        assertEquals("1", book.getStatus());
    }
    
    @Test
    public void testBookToString() {
        Book book = new Book();
        book.setId(1);
        book.setName("Test Book");
        String str = book.toString();
        
        assertTrue(str.contains("id=1"));
        assertTrue(str.contains("name='Test Book'"));
    }
}
