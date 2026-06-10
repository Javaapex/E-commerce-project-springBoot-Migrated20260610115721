package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.services.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
    }

    @Test
    public void testGetId() {
        // Test normal case
        user.setId(1);
        assertEquals(1, user.getId());

        // Test null case
        user.setId(null);
        assertThrows(NullPointerException.class, user::getId);

        // Test edge case
        user.setId(Integer.MAX_VALUE);
        assertEquals(Integer.MAX_VALUE, user.getId());
    }

    @Test
    public void testSetUsername() {
        // Test normal case
        user.setUsername("test");
        assertEquals("test", user.getUsername());

        // Test null case
        user.setUsername(null);
        assertEquals(null, user.getUsername());

        // Test edge case
        user.setUsername("a".repeat(256));
        assertEquals("a".repeat(256), user.getUsername());
    }

    @Test
    public void testGetEmail() {
        // Test normal case
        user.setEmail("test@example.com");
        assertEquals("test@example.com", user.getEmail());

        // Test null case
        user.setEmail(null);
        assertEquals(null, user.getEmail());

        // Test edge case
        user.setEmail("a".repeat(256));
        assertEquals("a".repeat(256), user.getEmail());
    }

    @Test
    public void testGetPassword() {
        // Test normal case
        user.setPassword("password");
        assertEquals("password", user.getPassword());

        // Test null case
        user.setPassword(null);
        assertEquals(null, user.getPassword());

        // Test edge case
        user.setPassword("a".repeat(256));
        assertEquals("a".repeat(256), user.getPassword());
    }

    @Test
    public void testGetRole() {
        // Test normal case
        user.setRole("admin");
        assertEquals("admin", user.getRole());

        // Test null case
        user.setRole(null);
        assertEquals(null, user.getRole());

        // Test edge case
        user.setRole("a".repeat(256));
        assertEquals("a".repeat(256), user.getRole());
    }

    @Test
    public void testGetAddress() {
        // Test normal case
        user.setAddress("123 Main St");
        assertEquals("123 Main St", user.getAddress());

        // Test null case
        user.setAddress(null);
        assertEquals(null, user.getAddress());

        // Test edge case
        user.setAddress("a".repeat(256));
        assertEquals("a".repeat(256), user.getAddress());
    }
}