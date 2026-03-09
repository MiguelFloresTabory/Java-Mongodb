package com.miguel.javamongodb.application.usecase;

import com.miguel.javamongodb.domain.model.User;
import com.miguel.javamongodb.domain.repository.UserRepository;

import java.util.List;

public class GetUsersUserCase {
    private final UserRepository userRepository;

    public GetUsersUserCase(UserRepository repository) {
        this.userRepository = repository;
    }

    public List<User> execute() {
       return userRepository.findAll();
    }
}
