package org.example.dao;

import org.example.model.User;

import java.util.List;
import java.util.Optional;

public interface UserDao {
    User save(User user) throws DaoException;
    Optional<User> findById(Long id) throws DaoException;
    List<User> findAll() throws DaoException;
    User update(User user) throws DaoException;
    boolean delete(Long id) throws DaoException;
}
