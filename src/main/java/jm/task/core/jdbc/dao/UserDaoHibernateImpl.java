package jm.task.core.jdbc.dao;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import jm.task.core.jdbc.model.User;
import jm.task.core.jdbc.util.Util;
import org.hibernate.Transaction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;


public class UserDaoHibernateImpl implements UserDao {
    private static final Logger logger = LoggerFactory.getLogger(UserDaoHibernateImpl.class);

    public UserDaoHibernateImpl() {

    }

    @Override
    public void createUsersTable() {
        Transaction transaction = null;
        try(Session session = Util.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            session.createNativeQuery("""
                CREATE TABLE IF NOT EXISTS users (
                id BIGINT AUTO_INCREMENT PRIMARY KEY, 
                first_name VARCHAR(255), 
                last_name VARCHAR(255), 
                age TINYINT)""").executeUpdate();
            transaction.commit();
            logger.info("Таблица users создана.");
        } catch (HibernateException e){
            logger.error("Произошла ошибка, таблица users не создана.", e);
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }

    @Override
    public void dropUsersTable() {
        Transaction transaction = null;
        try(Session session = Util.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.createNativeQuery("""
                 DROP TABLE IF EXISTS users
                """).executeUpdate();
            transaction.commit();
            logger.info("Таблица users удалена полностью.");
        } catch (HibernateException e){
            logger.error("Произошла ошибка, таблица users не удалена.", e);
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }

    @Override
    public void saveUser(String name, String lastName, byte age) {
        Transaction transaction = null;
        try (Session session = Util.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            User user = new User(name, lastName, age);
            session.persist(user);
            transaction.commit();
            logger.info("Пользователь создан: {} {}, {}.", name, lastName, age);
        } catch (HibernateException e){
            logger.error("Произошла ошибка, пользователь не создан", e);
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }

    @Override
    public void removeUserById(long id) {
        Transaction transaction = null;
        try(Session session = Util.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            User user = session.get(User.class, id);
            session.remove(user);
            transaction.commit();
            logger.info("Пользователь под №{} удален", id);
        } catch (HibernateException e){
            logger.error("Произошла ошибка, пользователь не удален", e);
            if (transaction != null) {
                transaction.rollback();
            }
        }
    }

    @Override
    public List<User> getAllUsers() {
        List<User> list = null;
        Transaction transaction = null;
        try(Session session = Util.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            list = session.createQuery("FROM User", User.class).list();
            transaction.commit();
            logger.debug("Выбранные пользователи: {}", list);
        } catch (HibernateException e){
            logger.error("Произошла ошибка, пользователи не выбраны", e);
            if (transaction != null) {
                transaction.rollback();
            }
        }
        return list;
    }

    @Override
    public void cleanUsersTable() {
        Transaction transaction = null;
        try(Session session = Util.getSessionFactory().openSession()){
            transaction = session.beginTransaction();
            session.createNativeQuery("TRUNCATE TABLE users").executeUpdate();
            transaction.commit();
            logger.info("Таблица users очищена полностью");
        } catch (HibernateException e){
            logger.error("Произошла ошибка, таблица users не очищена", e);
            if(transaction != null){
                transaction.rollback();
            }
        }
    }
}
