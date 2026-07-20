package jm.task.core.jdbc.dao;

import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDaoJDBCImpl implements UserDao {
    private static final Logger logger = LoggerFactory.getLogger(UserDaoJDBCImpl.class);

    public UserDaoJDBCImpl() {

    }

    //создание новой user table
    @Override
    public void createUsersTable() {
        String strCreateUserTable;
        strCreateUserTable= """
                CREATE TABLE IF NOT EXISTS users (
                id BIGINT AUTO_INCREMENT PRIMARY KEY, 
                first_name VARCHAR(255), 
                last_name VARCHAR(255), 
                age TINYINT)""";

        try(
                Connection connection = Util.getConnection();
                Statement statement = connection.createStatement();
        ){
            statement.executeUpdate(strCreateUserTable);
            logger.info("Таблица users создана.");
        } catch (SQLException e) {
            logger.error("Произошла ошибка, таблица users не создана.", e);
            throw new RuntimeException(e);
        }

    }

    //удаление user table
    @Override
    public void dropUsersTable() {
        String strDropUsersTable = """
                DROP TABLE IF EXISTS users
                """;
        try(
                Connection connection = Util.getConnection();
                Statement statement = connection.createStatement();
        ){
            statement.executeUpdate(strDropUsersTable);
            logger.info("Таблица users удалена полностью.");
        } catch (SQLException e) {
            logger.error("Произошла ошибка, таблица users не удалена.", e);
            throw new RuntimeException(e);

        }
    }

    //создать user
    @Override
    public void saveUser(String name, String lastName, byte age) {
        String strSaveUser = """
                INSERT INTO users (first_name, last_name, age)
                VALUES (?, ?, ?)
                """;
        try(
                Connection connection = Util.getConnection();
               PreparedStatement statement = connection.prepareStatement(strSaveUser);
                ){
            statement.setString(1, name);
            statement.setString(2, lastName);
            statement.setByte(3, age);
            statement.executeUpdate();
            logger.info("Пользователь создан: {} {}, {}.", name, lastName, age);
        } catch (SQLException e) {
            logger.error("Произошла ошибка, пользователь не создан", e);
            throw new RuntimeException(e);
        }
    }

    //удалить пользователя по id
    @Override
    public void removeUserById(long id) {
        String strRemoveUserById = """
                DELETE FROM users WHERE id = ?
                """;
        try(
                Connection connection = Util.getConnection();
                PreparedStatement statement = connection.prepareStatement(strRemoveUserById);
                ){
            statement.setLong(1, id);
            statement.executeUpdate();
            logger.info("Пользователь под №{} удален", id);
        } catch (SQLException e) {
            logger.error("Произошла ошибка, пользователь не удален", e);
            throw new RuntimeException(e);
        }

    }

    @Override
    public List<User> getAllUsers() {
        String strGetAllUsers = """
                SELECT * FROM users
                """;
        List<User> list = new ArrayList<>();
        try(
                Connection connection = Util.getConnection();
                Statement statement = connection.createStatement();
                ResultSet result = statement.executeQuery(strGetAllUsers);
                ) {

            while (result.next()){
                list.add(new User(
                        result.getLong("id"),
                        result.getString("first_name"),
                        result.getString("last_name"),
                        result.getByte("age"))
                );
            }

            logger.debug("Выбранные пользователи: {}", list);
        } catch (SQLException e) {
            logger.error("Произошла ошибка, пользователи не выбраны", e);
            throw new RuntimeException(e);
        }
        return list;
    }

    @Override
    public void cleanUsersTable() {
        String strCleanUsersTable = "TRUNCATE TABLE users";

        try(
                Connection connection = Util.getConnection();
                Statement statement = connection.createStatement();
                ){
            statement.executeUpdate(strCleanUsersTable);
            logger.info("Таблица users очищена полностью");
        } catch (SQLException e) {
            logger.error("Произошла ошибка, таблица users не очищена", e);
            throw new RuntimeException(e);
        }
    }
}
