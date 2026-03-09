package com.miguel.javamongodb.application.usecase;

import com.miguel.javamongodb.domain.model.User;
import com.miguel.javamongodb.infrastructure.persistence.MongoUserRepository;

public class EditUserUseCase {

    private final MongoUserRepository repository;

    public EditUserUseCase(MongoUserRepository repository) {
        this.repository = repository;
    }

    public void execute(User user, String iduser) {
        repository.update(user, iduser);
    }
}