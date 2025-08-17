package org.example;

import org.example.dao.DaoException;
import org.example.dao.UserDao;
import org.example.dao.UserDaoImpl;
import org.example.model.User;
import org.example.service.UserService;
import org.example.util.HibernateUtil;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final UserService userService = new UserService( new UserDaoImpl());

    public static void main(String[] args) {
        try {
            runMenu();
        } finally {
            HibernateUtil.shutdown();
            scanner.close();
        }
    }

    private static void runMenu() {
        while (true) {
            System.out.println("\n--- User Service ---");
            System.out.println("1. Create user");
            System.out.println("2. List all users");
            System.out.println("3. Get user by id");
            System.out.println("4. Update user");
            System.out.println("5. Delete user");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> createUser();
                    case "2" -> listUsers();
                    case "3" -> getUserById();
                    case "4" -> updateUser();
                    case "5" -> deleteUser();
                    case "0" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Unknown option");
                }
            } catch (DaoException dex) {
                System.err.println("DB error: " + dex.getMessage());
            } catch (Exception ex) {
                System.err.println("Error: " + ex.getMessage());
            }
        }
    }

    private static void createUser() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Age: ");
        Integer age = Integer.parseInt(scanner.nextLine().trim());

        User saved = userService.createUser(name, email, age);
        System.out.println("Saved: " + saved);
    }

    private static void listUsers() {
        List<User> users = userService.getAllUsers();
        users.forEach(System.out::println);
    }

    private static void getUserById() {
        System.out.print("Id: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        Optional<User> opt = userService.getUser(id);
        opt.ifPresentOrElse(System.out::println, () -> System.out.println("User not found"));
    }

    private static void updateUser() {
        System.out.print("Id: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        Optional<User> opt = userService.getUser(id);
        if (opt.isEmpty()) {
            System.out.println("User not found");
            return;
        }
        User user = opt.get();
        System.out.println("Current: " + user);
        System.out.print("New name (enter для пропуска): ");
        String name = scanner.nextLine().trim();
        if (!name.isEmpty()) user.setName(name);

        System.out.print("New email (enter для пропуска): ");
        String email = scanner.nextLine().trim();
        if (!email.isEmpty()) user.setEmail(email);

        System.out.print("New age (enter для пропуска): ");
        String ageStr = scanner.nextLine().trim();
        if (!ageStr.isEmpty()) user.setAge(Integer.parseInt(ageStr));

        User updated = userService.updateUser(user);
        System.out.println("Updated: " + updated);
    }

    private static void deleteUser() {
        System.out.print("Id: ");
        Long id = Long.parseLong(scanner.nextLine().trim());
        boolean deleted = userService.deleteUser(id);
        System.out.println(deleted ? "Deleted" : "Not found");
    }
}
