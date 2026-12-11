package org.informatics.dao;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.informatics.configuration.SessionFactoryUtil;
import org.informatics.entity.Company;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompanyDaoTest {

    private static SessionFactory sessionFactory;

    @BeforeAll
    static void setup() {
        sessionFactory = SessionFactoryUtil.getSessionFactory();
    }

    @BeforeEach
    void clean() {
        sessionFactory.getSchemaManager().truncateMappedObjects();
    }

    @AfterAll
    static void close() {
        sessionFactory.close();
    }

    @Test
    void whenValid_thenCreateCompany() {
        Company company = Company.builder()
                .name("Компания ЕООД")
                .eik("100000001")
                .address("София, бул. Тотлебен 35")
                .build();
        CompanyDao.create(company);

        assertNotNull(company.getId());
        try (Session session = sessionFactory.openSession()) {
            Company found = session.find(Company.class, company.getId());
            assertEquals("Компания ЕООД", found.getName());
            assertEquals("100000001", found.getEik());
            assertEquals("София, бул. Тотлебен 35", found.getAddress());
        }
    }
}