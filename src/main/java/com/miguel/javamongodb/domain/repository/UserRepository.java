package com.miguel.javamongodb.domain.repository;

import com.miguel.javamongodb.domain.model.User;

import java.util.List;

public interface UserRepository {
    void save(User user);
    List<User> findAll();
    void delete(String id);
    void update(User user, String iduser);
    User findUserxId(String iduser);
}
