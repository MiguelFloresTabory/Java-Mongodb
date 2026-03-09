package com.miguel.javamongodb;

import com.miguel.javamongodb.application.usecase.*;
import com.miguel.javamongodb.domain.model.User;
import com.miguel.javamongodb.infrastructure.persistence.MongoUserRepository;
import com.mongodb.MongoWriteException;

import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final MongoUserRepository userRepository = new MongoUserRepository();
    private static final CreateUserUseCase createUserUseCase = new CreateUserUseCase(userRepository);
    private static final GetUsersUserCase getUsersUserCase = new GetUsersUserCase(userRepository);
    private static final DeleteUserUseCase deleteUserUseCase = new DeleteUserUseCase(userRepository);
    private static final EditUserUseCase editUserUseCase = new EditUserUseCase(userRepository);
    private static final GetUserxIdUseCase getUserxIdUseCase = new GetUserxIdUseCase(userRepository);
    public static void main(String[] args) {
        mainMenu();
        scanner.close();
        System.out.println("Program exited. Goodbye!");
    }

    private static void mainMenu() {
        boolean running = true;

        while (running) {
            System.out.println("===== User Management Menu =====");
            System.out.println("1. Register a user");
            System.out.println("2. Show All users");
            System.out.println("3. Delete User");
            System.out.println("4. Edit User");
            System.out.println("5. User x ID User");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> registerUser();
                case 2 -> showAllUsers();
                case 3 -> deleteUser();
                case 4 -> editUser();
                case 5 -> findUserById();
                case 0 -> running = false;
                default -> System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }

    private static void deleteUser() {
        try {
            System.out.println("Enter user ID");
            String userId = scanner.nextLine();
            deleteUserUseCase.execute(userId);

        }catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private static void registerUser() {
        User newUser = readUserInput();
        try {
            createUserUseCase.execute(newUser);
            System.out.println("User registered successfully!\n");
        } catch (MongoWriteException e) {
            handleDuplicateError(e);
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }

    private static User readUserInput() {
        System.out.print("Enter user ID: ");
        String userId = scanner.nextLine();

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter email: ");
        String email = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // consume newline

        return new User(userId, fullName, email, age);
    }

    private static void showAllUsers() {
        try {
            System.out.println("*******************10 Users*************************");
            for (User user : getUsersUserCase.execute()) {
                System.out.println("Id: " + user.getId() + " - Name: " + user.getName() + " - Email: " + user.getEmail() + " Age: "+ user.getAge());
            }

            System.out.println("********************************************");

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }

        // Mapear los Document a objetos User
    }


    private static void editUser() {
        try {
            System.out.println("List of Users:");
            showAllUsers();
            System.out.print("Enter the ID of the user to edit: ");
            String idToEdit = scanner.nextLine();
            if(idToEdit.equals("") || idToEdit.equals(null)){
                System.out.println("Invalid ID User!!!!");
                return;
            }
            User user = getUserxIdUseCase.execute(idToEdit);
            if(user == null){
                return;

            }
            System.out.println("Leave field empty to skip editing it.");
            String newName = readUserField("Enter new full name: ");
            String newEmail = readUserField("Enter new email: ");
            String ageInput = readUserField("Enter new age: ");
            Integer newAge = null;
            if (!ageInput.isEmpty()) {
                try {
                    newAge = Integer.parseInt(ageInput);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid age input. Skipping age update.");
                    return;

                }
            }

            User updatedUser = new User(idToEdit,newName.isEmpty() ? null : newName, newEmail.isEmpty() ? null : newEmail, newAge );

            editUserUseCase.execute(updatedUser, idToEdit);
            System.out.println("The user was edited successfully!");

        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }


    private static String readUserField(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static void findUserById() {
        System.out.print("Enter the ID of the user to find: ");
        String idToFind = scanner.nextLine();

        try {
            User user = getUserxIdUseCase.execute(idToFind);
            if (user != null) {
                System.out.println("User found:");
                System.out.println("Id: " + user.getId());
                System.out.println("Name: " + user.getName());
                System.out.println("Email: " + user.getEmail());
                System.out.println("Age: " + user.getAge());
            }
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }



    private static void handleDuplicateError(MongoWriteException e) {
        if (e.getError().getCode() == 11000) {
            String message = e.getError().getMessage();
            if (message.contains("id_1")) {
                System.out.println("Error: A user with this ID already exists!\n");
            } else if (message.contains("email_1")) {
                System.out.println("Error: A user with this email already exists!\n");
            } else {
                System.out.println("Error: Duplicate key detected!\n");
            }
        } else {
            System.out.println("Database error: " + e.getMessage() + "\n");
        }
    }
}