package jm.task.core.jdbc;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.service.UserService;
import jm.task.core.jdbc.service.UserServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        UserService userService = new UserServiceImpl();

        userService.createUsersTable();

        userService.saveUser("Alex", "Voronov", (byte) 23);
        System.out.println("User Alex Voronov создан");

        userService.saveUser("Victor", "Ivanov", (byte) 21);
        System.out.println("User Victor Ivanov создан");

        userService.saveUser("Max", "Lavrov", (byte) 34);
        System.out.println("User Max Lavrov создан");

        userService.saveUser("Vorew", "Ywerwor", (byte) 19);
        System.out.println("User Vorew Ywerwor создан");

        userService.removeUserById(3);

        List<User> users = userService.getAllUsers();

        for (User user : users) {
            System.out.println(user);
        }

        userService.dropUsersTable();

    }
}
