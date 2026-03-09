package com.miguel.javamongodb.infrastructure.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class MongoConnection {

    private static final MongoClient client = MongoClients.create(
            "mongodb://javauser:123456@localhost:27017/javadatabaseorders"
    );

    public static MongoDatabase getDatabase() {
        return client.getDatabase("javadatabaseorders");
    }


}