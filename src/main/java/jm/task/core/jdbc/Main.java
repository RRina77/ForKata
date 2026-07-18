package jm.task.core.jdbc;

import jm.task.core.jdbc.dao.UserDao;
import jm.task.core.jdbc.dao.UserDaoJDBCImpl;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;

public class Main {
    public static void main(String[] args) {
        UserDao userDao = new UserDaoJDBCImpl();

        userDao.createUsersTable();

        userDao.saveUser("Alex", "Voronov", (byte) 23);
        System.out.println("User Alex Voronov создан");

        userDao.saveUser("Victor", "Ivanov", (byte) 21);
        System.out.println("User Victor Ivanov создан");

        userDao.saveUser("Max", "Lavrov", (byte) 34);
        System.out.println("User Max Lavrov создан");

        userDao.saveUser("Vorew", "Ywerwor", (byte) 19);
        System.out.println("User Vorew Ywerwor создан");

        userDao.removeUserById(3);

        userDao.getAllUsers();

        userDao.dropUsersTable();

    }
}
