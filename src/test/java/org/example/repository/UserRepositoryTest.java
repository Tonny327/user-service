package org.example.repository;

import org.example.model.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    private User testUser1;
    private User testUser2;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();

        testUser1 = new User();
        testUser1.setName("John Doe");
        testUser1.setEmail("john@example.com");
        testUser1.setAge(25);
        testUser1.setCreatedAt(LocalDateTime.now());

        testUser2 = new User();
        testUser2.setName("Jane Smith");
        testUser2.setEmail("jane@example.com");
        testUser2.setAge(30);
        testUser2.setCreatedAt(LocalDateTime.now());
    }

    @Test
    void saveUser_Success() {
        // When
        User savedUser = userRepository.save(testUser1);

        // Then
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getName()).isEqualTo("John Doe");
        assertThat(savedUser.getEmail()).isEqualTo("john@example.com");
        assertThat(savedUser.getAge()).isEqualTo(25);
        assertThat(savedUser.getCreatedAt()).isNotNull();
    }

    @Test
    void findById_UserExists_ReturnsUser() {
        // Given
        User savedUser = userRepository.save(testUser1);

        // When
        Optional<User> foundUser = userRepository.findById(savedUser.getId());

        // Then
        assertThat(foundUser).isPresent();
        assertThat(foundUser.get().getName()).isEqualTo("John Doe");
        assertThat(foundUser.get().getEmail()).isEqualTo("john@example.com");
    }

    @Test
    void findById_UserNotExists_ReturnsEmpty() {
        // When
        Optional<User> foundUser = userRepository.findById(999L);

        // Then
        assertThat(foundUser).isEmpty();
    }

    @Test
    void findAll_ReturnsAllUsers() {
        // Given
        userRepository.save(testUser1);
        userRepository.save(testUser2);

        // When
        List<User> users = userRepository.findAll();

        // Then
        assertThat(users).hasSize(2);
        assertThat(users).extracting("name")
                .containsExactlyInAnyOrder("John Doe", "Jane Smith");
        assertThat(users).extracting("email")
                .containsExactlyInAnyOrder("john@example.com", "jane@example.com");
    }

    @Test
    void findAll_NoUsers_ReturnsEmptyList() {
        // When
        List<User> users = userRepository.findAll();

        // Then
        assertThat(users).isEmpty();
    }

    @Test
    void existsByEmail_EmailExists_ReturnsTrue() {
        // Given
        userRepository.save(testUser1);

        // When
        boolean exists = userRepository.existsByEmail("john@example.com");

        // Then
        assertThat(exists).isTrue();
    }

    @Test
    void existsByEmail_EmailNotExists_ReturnsFalse() {
        // Given
        userRepository.save(testUser1);

        // When
        boolean exists = userRepository.existsByEmail("nonexistent@example.com");

        // Then
        assertThat(exists).isFalse();
    }

    @Test
    void deleteById_UserExists_DeletesUser() {
        // Given
        User savedUser = userRepository.save(testUser1);
        assertThat(userRepository.findById(savedUser.getId())).isPresent();

        // When
        userRepository.deleteById(savedUser.getId());

        // Then
        assertThat(userRepository.findById(savedUser.getId())).isEmpty();
    }

    @Test
    void deleteById_UserNotExists_NoException() {
        // When & Then - should not throw exception
        userRepository.deleteById(999L);
    }

    @Test
    void saveUser_WithId_UpdatesExistingUser() {
        // Given
        User savedUser = userRepository.save(testUser1);
        savedUser.setName("Updated Name");
        savedUser.setAge(35);

        // When
        User updatedUser = userRepository.save(savedUser);

        // Then
        assertThat(updatedUser.getId()).isEqualTo(savedUser.getId());
        assertThat(updatedUser.getName()).isEqualTo("Updated Name");
        assertThat(updatedUser.getAge()).isEqualTo(35);
        assertThat(updatedUser.getEmail()).isEqualTo("john@example.com"); // unchanged
    }

    @Test
    void saveUser_WithNullValues_HandledCorrectly() {
        // Given
        User userWithNulls = new User();
        userWithNulls.setName("Test User");
        userWithNulls.setEmail("test@example.com");
        userWithNulls.setAge(25);
        // createdAt will be null initially, but should be set by @CreatedDate

        // When
        User savedUser = userRepository.save(userWithNulls);

        // Then
        assertThat(savedUser).isNotNull();
        assertThat(savedUser.getId()).isNotNull();
        assertThat(savedUser.getName()).isEqualTo("Test User");
        assertThat(savedUser.getCreatedAt()).isNotNull(); // Should be set by auditing
    }

    @Test
    void findById_AfterDelete_ReturnsEmpty() {
        // Given
        User savedUser = userRepository.save(testUser1);
        Long userId = savedUser.getId();

        // When
        userRepository.deleteById(userId);

        // Then
        Optional<User> foundUser = userRepository.findById(userId);
        assertThat(foundUser).isEmpty();
    }

    @Test
    void saveMultipleUsers_AllSavedCorrectly() {
        // Given
        User user3 = new User();
        user3.setName("Bob Wilson");
        user3.setEmail("bob@example.com");
        user3.setAge(45);
        user3.setCreatedAt(LocalDateTime.now());

        // When
        userRepository.save(testUser1);
        userRepository.save(testUser2);
        userRepository.save(user3);

        // Then
        List<User> allUsers = userRepository.findAll();
        assertThat(allUsers).hasSize(3);
        assertThat(allUsers).extracting("name")
                .containsExactlyInAnyOrder("John Doe", "Jane Smith", "Bob Wilson");
    }
}
