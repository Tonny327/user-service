package org.example.dao;

import org.assertj.core.api.WithAssertions;
import org.example.model.User;
import org.example.testutil.HibernateTestUtil;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;
import java.util.Optional;

@Testcontainers
class UserDaoIntegrationTest implements WithAssertions {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:15-alpine")
            .withDatabaseName("userdb_test")
            .withUsername("user_app")
            .withPassword("qwerty");

    static SessionFactory sessionFactory;
    static UserDao userDao;

    @BeforeAll
    static void init() {
        sessionFactory = HibernateTestUtil.buildSessionFactory(
                postgres.getJdbcUrl(),
                postgres.getUsername(),
                postgres.getPassword()
        );
        userDao = new UserDaoImpl(sessionFactory);
    }

    @AfterAll
    static void close() {
        if (sessionFactory != null) sessionFactory.close();
    }

    private User u(String name, String email, int age) {
        return new User(name, email, age);
    }

    @Test
    void save_assignsIdAndCreatedAt() {
        User saved = userDao.save(u("Alice", "alice@example.com", 28));
        assertThat(saved.getId()).isNotNull().isPositive();
        assertThat(saved.getCreatedAt()).isNotNull();
    }

    @Test
    void findById_returnsSaved() {
        User saved = userDao.save(u("Bob", "bob@example.com", 30));
        Optional<User> found = userDao.findById(saved.getId());
        assertThat(found).isPresent();
        assertThat(found.get().getEmail()).isEqualTo("bob@example.com");
    }

    @Test
    void findAll_returnsList() {
        userDao.save(u("Carl", "carl@example.com", 22));
        userDao.save(u("Dina", "dina@example.com", 21));
        List<User> all = userDao.findAll();
        assertThat(all).isNotEmpty();
        assertThat(all).extracting(User::getEmail)
                .contains("carl@example.com", "dina@example.com");
    }

    @Test
    void update_modifiesFields() {
        User saved = userDao.save(u("Eva", "eva@example.com", 25));
        saved.setName("Eva Updated");
        saved.setAge(26);
        User updated = userDao.update(saved);

        assertThat(updated.getName()).isEqualTo("Eva Updated");
        assertThat(updated.getAge()).isEqualTo(26);

        Optional<User> fromDb = userDao.findById(saved.getId());
        assertThat(fromDb).isPresent();
        assertThat(fromDb.get().getName()).isEqualTo("Eva Updated");
    }

    @Test
    void delete_removesUser() {
        User saved = userDao.save(u("Fred", "fred@example.com", 35));
        boolean deleted = userDao.delete(saved.getId());
        assertThat(deleted).isTrue();
        assertThat(userDao.findById(saved.getId())).isEmpty();
    }

    @Test
    void findById_returnsEmptyWhenNotExists() {
        assertThat(userDao.findById(-1L)).isEmpty();
    }

    @Test
    void save_failsOnNullEmail() {
        User bad = u("NoEmail", null, 20);
        assertThatThrownBy(() -> userDao.save(bad))
                .isInstanceOf(RuntimeException.class);
    }
}

