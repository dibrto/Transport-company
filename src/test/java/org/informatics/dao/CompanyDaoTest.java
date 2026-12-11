package org.informatics.dao;

import org.hibernate.Session;
import org.informatics.entity.Company;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class CompanyDaoTest extends BaseDaoTest {

    @Test
    void givenValidCompany_whenCreate_thenSaved() {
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

    @Test
    void givenTwoCompanies_whenGetAll_thenBothReturned() {
        Company first = Company.builder()
                .name("Компания ЕООД")
                .eik("100000001")
                .address("София, бул. Тотлебен 35")
                .build();
        Company second = Company.builder()
                .name("Нова ООД")
                .eik("200000002")
                .address("Пловдив")
                .build();
        CompanyDao.create(first);
        CompanyDao.create(second);

        List<Company> all = CompanyDao.getAll();

        assertEquals(2, all.size());
        assertTrue(all.stream().anyMatch(c -> c.getId().equals(first.getId())));
        assertTrue(all.stream().anyMatch(c -> c.getId().equals(second.getId())));
    }

    @Test
    void givenExistingCompany_whenUpdate_thenChangesSaved() {
        Company company = Company.builder()
                .name("Компания ЕООД")
                .eik("100000001")
                .address("София, бул. Тотлебен 35")
                .build();
        CompanyDao.create(company);

        Company changes = Company.builder()
                .name("Нова ООД")
                .eik("200000002")
                .address("Пловдив")
                .build();
        CompanyDao.update(company.getId(), changes);

        try (Session session = sessionFactory.openSession()) {
            Company found = session.find(Company.class, company.getId());
            assertEquals("Нова ООД", found.getName());
            assertEquals("200000002", found.getEik());
            assertEquals("Пловдив", found.getAddress());
        }
    }

    @Test
    void givenMissingId_whenUpdate_thenThrows() {
        Company changes = Company.builder()
                .name("Нова ООД")
                .eik("200000002")
                .address("Пловдив")
                .build();
        UUID missingId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () -> CompanyDao.update(missingId, changes));
    }

    @Test
    void givenExistingCompany_whenDelete_thenRemoved() {
        Company company = Company.builder()
                .name("Компания ЕООД")
                .eik("100000001")
                .address("София, бул. Тотлебен 35")
                .build();
        CompanyDao.create(company);

        CompanyDao.delete(company.getId());

        try (Session session = sessionFactory.openSession()) {
            assertNull(session.find(Company.class, company.getId()));
        }
    }

    @Test
    void givenMissingId_whenDelete_thenThrows() {
        UUID missingId = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () -> CompanyDao.delete(missingId));
    }
}