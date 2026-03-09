package com.miguel.javamongodb.infrastructure.persistence;

import com.miguel.javamongodb.domain.model.User;
import com.miguel.javamongodb.domain.repository.UserRepository;
import com.miguel.javamongodb.infrastructure.config.MongoConnection;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoCursor;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class MongoUserRepository implements UserRepository {

    private final MongoCollection<Document> collection;

    public MongoUserRepository() {
        collection = MongoConnection
                .getDatabase()
                .getCollection("users");
    }

    @Override
    public void save(User user) {
        Document doc = new Document("id", user.getId())  // incluye id
                .append("name", user.getName())
                .append("age", user.getAge())
                .append("email", user.getEmail()); // si tu User tiene email

        collection.insertOne(doc);
    }

    @Override
    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        try (MongoCursor<Document> cursor = collection.find().iterator()) {
            while (cursor.hasNext()) {
                Document doc = cursor.next();
                users.add(new User(
                        doc.getString("id"),       // mapea id
                        doc.getString("name"),
                        doc.getString("email"),    // si existe
                        doc.getInteger("age")
                ));
            }
        }
        return users;
    }

    @Override
    public void delete(String id) {
        try {
            Document query = new Document("id", id);

            Document deletedUser = collection.findOneAndDelete(query);

            if (deletedUser != null) {
                System.out.println("User with id " + id + " deleted successfully.");
            } else {
                System.out.println("No user found with id " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(User user, String id) {
        try {
            Document query = new Document("id", id);

            // Crear un documento solo con campos a actualizar
            Document fieldsToUpdate = new Document();
            if (user.getName() != null) fieldsToUpdate.append("name", user.getName());
            if (user.getEmail() != null) fieldsToUpdate.append("email", user.getEmail());
            if (user.getAge() != null) fieldsToUpdate.append("age", user.getAge());

            if (fieldsToUpdate.isEmpty()) {
                System.out.println("No fields to update for user with id " + id);
                return;
            }

            Document update = new Document("$set", fieldsToUpdate);

            var result = collection.updateOne(query, update);

            if (result.getMatchedCount() > 0) {
                System.out.println("User with id " + id + " updated successfully.");
            } else {
                System.out.println("No user found with id " + id);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public User findUserxId(String iduser) {
        try {
            // Buscamos el documento donde "id" == iduser
            Document query = new Document("id", iduser);
            Document doc = collection.find(query).first();

            if (doc != null) {
                return new User(
                        doc.getString("id"),
                        doc.getString("name"),
                        doc.getString("email"),
                        doc.getInteger("age")
                );
            } else {
                System.out.println("No user found with id " + iduser);
                return null;
            }

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}