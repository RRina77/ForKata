package jm.task.core.jdbc.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Util {

    private static SessionFactory sessionFactory; // настройки

    static  {  // функция на один раз
        sessionFactory =
                new Configuration()
                        .configure()  //hibernate.cfg.xml
                        .buildSessionFactory(); // подключение
    }

    public static SessionFactory getSessionFactory(){
        return sessionFactory;
    }


    private static final String DB_URL = "jdbc:mysql://localhost:3306/testdatabase";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "Typeetypovo2";

    public static Connection getConnection() {
        try {
           return DriverManager.getConnection(
                   DB_URL,
                   DB_USERNAME,
                   DB_PASSWORD
           );
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка подключения к базе данных", e);
        }
    }
}
