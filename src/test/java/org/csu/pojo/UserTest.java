package org.csu.pojo;


import org.junit.Test;
import static org.junit.Assert.*;

/**
 * User POJO Test
 */
public class UserTest {

    @Test
    public void testUserCreation() {
        User user = new User();
        user.setId(1);
        user.setName("Test User");
        user.setEmail("test@example.com");
        user.setPassword("password123");
        user.setRole("USER");
        user.setStatus("1");
        
        assertEquals(Integer.valueOf(1), user.getId());
        assertEquals("Test User", user.getName());
        assertEquals("test@example.com", user.getEmail());
        assertEquals("password123", user.getPassword());
        assertEquals("USER", user.getRole());
        assertEquals("1", user.getStatus());
    }
    
    @Test
    public void testUserConstructor() {
        User user = new User(1, "Test", "pass", "test@test.com", "ADMIN", "1");
        
        assertEquals(Integer.valueOf(1), user.getId());
        assertEquals("Test", user.getName());
        assertEquals("pass", user.getPassword());
        assertEquals("test@test.com", user.getEmail());
        assertEquals("ADMIN", user.getRole());
        assertEquals("1", user.getStatus());
    }
    
    @Test
    public void testUserToString() {
        User user = new User(1, "Test", "pass", "test@test.com", "USER", "1");
        String str = user.toString();
        
        assertTrue(str.contains("id=1"));
        assertTrue(str.contains("name='Test'"));
        assertTrue(str.contains("email='test@test.com'"));
    }
}