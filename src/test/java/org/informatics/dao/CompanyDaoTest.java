package org.informatics.dao;

import org.hibernate.Session;
import org.informatics.entity.Company;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CompanyDaoTest extends BaseDaoTest {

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