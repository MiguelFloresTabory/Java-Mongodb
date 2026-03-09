package com.miguel.javamongodb.application.usecase;

import com.miguel.javamongodb.domain.model.User;
import com.miguel.javamongodb.domain.repository.UserRepository;

public class CreateUserUseCase {

    private final UserRepository userRepository;

    public CreateUserUseCase(UserRepository repository) {
        this.userRepository = repository;
    }

    public void execute(User user) {
        userRepository.save(user);
    }
}