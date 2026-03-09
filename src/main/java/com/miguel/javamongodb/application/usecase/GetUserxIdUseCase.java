package com.miguel.javamongodb.application.usecase;

import com.miguel.javamongodb.domain.model.User;
import com.miguel.javamongodb.domain.repository.UserRepository;

import java.util.List;

public class GetUserxIdUseCase {
    private final UserRepository userRepository;

    public GetUserxIdUseCase(UserRepository repository) {
        this.userRepository = repository;
    }

    public User execute(String id) {
        return userRepository.findUserxId(id);
    }
}
