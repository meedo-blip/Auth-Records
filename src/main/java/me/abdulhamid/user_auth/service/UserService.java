package me.abdulhamid.user_auth.service;

import me.abdulhamid.user_auth.model.User;

import java.util.List;

public interface UserService {
    User save(User user);

    List<User> findAll();

    User findById(long id);

    void deleteById(long id);

    User update(User user);
}
