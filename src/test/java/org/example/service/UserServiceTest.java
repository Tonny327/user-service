package org.example.service;

import org.example.dao.UserDao;
import org.example.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserDao userDao;

    @InjectMocks
    private UserService userService;

    private User sampleUser;

    @BeforeEach
    void setUp() {
        sampleUser = new User("Alice", "alice@example.com", 25);
        sampleUser.setId(1L);
    }

    @Test
    void createUser_savesUserAndReturnsIt() {
        when(userDao.save(any(User.class))).thenReturn(sampleUser);

        User result = userService.createUser("Alice", "alice@example.com", 25);

        assertThat(result).isEqualTo(sampleUser);
        verify(userDao).save(any(User.class));
    }

    @Test
    void createUser_throwsExceptionOnInvalidData() {
        assertThatThrownBy(() -> userService.createUser("", "mail", 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Name");

        assertThatThrownBy(() -> userService.createUser("Bob", "", 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Email");

        assertThatThrownBy(() -> userService.createUser("Bob", "bob@mail.com", -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Age");
    }

    @Test
    void getUser_returnsUserIfExists() {
        when(userDao.findById(1L)).thenReturn(Optional.of(sampleUser));

        Optional<User> result = userService.getUser(1L);

        assertThat(result).isPresent().contains(sampleUser);
        verify(userDao).findById(1L);
    }

    @Test
    void getAllUsers_returnsList() {
        when(userDao.findAll()).thenReturn(List.of(sampleUser));

        List<User> result = userService.getAllUsers();

        assertThat(result).containsExactly(sampleUser);
        verify(userDao).findAll();
    }

    @Test
    void updateUser_updatesAndReturnsUser() {
        when(userDao.update(sampleUser)).thenReturn(sampleUser);

        User result = userService.updateUser(sampleUser);

        assertThat(result).isEqualTo(sampleUser);
        verify(userDao).update(sampleUser);
    }

    @Test
    void updateUser_throwsIfIdIsNull() {
        User newUser = new User("New", "new@mail.com", 20);
        newUser.setId(null);

        assertThatThrownBy(() -> userService.updateUser(newUser))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("id");
    }

    @Test
    void deleteUser_deletesById() {
        when(userDao.delete(1L)).thenReturn(true);

        boolean deleted = userService.deleteUser(1L);

        assertThat(deleted).isTrue();
        verify(userDao).delete(1L);
    }
}

