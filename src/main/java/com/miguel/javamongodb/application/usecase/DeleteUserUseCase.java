package com.miguel.javamongodb.application.usecase;

import com.miguel.javamongodb.domain.model.User;
import com.miguel.javamongodb.domain.repository.UserRepository;

import java.util.List;

public class DeleteUserUseCase {
    private final UserRepository userRepository;

    public DeleteUserUseCase(UserRepository repository) {
        this.userRepository = repository;
    }

    public void execute(String id) {
        userRepository.delete(id);
    }
}
