package gr.hua.kantinakias.entity;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class UserTest {

    @Test
    void exposesEmailAsUsernameAndRoleAsAuthority() {
        User user = new User("owner@example.com", "bcrypt-hash", Role.OWNER);

        assertEquals("owner@example.com", user.getUsername());
        assertEquals("bcrypt-hash", user.getPassword());
        assertEquals(
                new SimpleGrantedAuthority("ROLE_OWNER"),
                user.getAuthorities().iterator().next());
        assertTrue(user.isEnabled());
        assertTrue(user.isAccountNonExpired());
        assertTrue(user.isAccountNonLocked());
        assertTrue(user.isCredentialsNonExpired());
    }
}
