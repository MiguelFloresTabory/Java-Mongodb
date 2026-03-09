package com.miguel.javamongodb.domain.model;

public class User {
    private final String id; // puede generarse automáticamente
    private final String name;
    private final String email;
    private final Integer age;

    public User(String id, String name, String email, Integer age) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public Integer getAge() { return age; }
}