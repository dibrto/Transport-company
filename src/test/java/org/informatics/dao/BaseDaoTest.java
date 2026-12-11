package org.informatics.dao;

import org.h2.tools.Server;
import org.hibernate.SessionFactory;
import org.informatics.configuration.SessionFactoryUtil;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import java.sql.SQLException;

abstract class BaseDaoTest {

    protected static SessionFactory sessionFactory;
    private static Server h2Console;

    @BeforeAll
    static void setup() {
        sessionFactory = SessionFactoryUtil.getSessionFactory();
        try {
            h2Console = Server.createWebServer("-webPort", "8082").start();
        } catch (SQLException e) {
            // port busy (e.g. another debug session): tests still run, only the console is missing
            h2Console = null;
        }
    }

    @BeforeEach
    void clean() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @AfterAll
    static void close() {
        if (h2Console != null) {
            h2Console.stop();
        }
        sessionFactory.close();
    }
}
