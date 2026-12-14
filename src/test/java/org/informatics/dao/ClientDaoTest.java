package org.informatics.dao;

import org.hibernate.Session;
import org.informatics.entity.Client;
import org.informatics.entity.Company;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class ClientDaoTest extends BaseDaoTest {
    @Test
    void givenValidClient_whenCreate_thenSaved() {
        Company company = createCompany();

        Client client = Client.builder()
                .company(company)
                .name("Клиент ООД")
                .eik("900000009")
                .address("София")
                .phone("0888888888")
                .build();
        ClientDao.create(client);

        assertNotNull(client.getId());
        try (Session session = sessionFactory.openSession()) {
            Client found = session.find(Client.class, client.getId());

            assertEquals("Клиент ООД", found.getName());
            assertEquals("900000009", found.getEik());
            assertEquals("София", found.getAddress());
            assertEquals("0888888888", found.getPhone());
            assertEquals(company.getId(), found.getCompany().getId());
        }
    }

    @Test
    void givenExistingClient_whenUpdate_thenChangesSaved() {
        Company company = createCompany();
        Client client = createClient(company);

        Client changes = Client.builder()
                .name("Нов клиент ЕООД")
                .eik("200000002")
                .address("Пловдив")
                .phone("0899999999")
                .build();
        ClientDao.update(client.getId(), changes);

        try (Session session = sessionFactory.openSession()) {
            Client found = session.find(Client.class, client.getId());
            assertEquals("Нов клиент ЕООД", found.getName());
            assertEquals("200000002", found.getEik());
            assertEquals("Пловдив", found.getAddress());
            assertEquals("0899999999", found.getPhone());
            assertEquals(company.getId(), found.getCompany().getId());   // company is not changed
        }
    }

    @Test
    void givenMissingId_whenUpdate_thenThrows() {
        Client changes = Client.builder()
                .name("Нов клиент ЕООД")
                .eik("200000002")
                .address("Пловдив")
                .phone("0899999999")
                .build();
        UUID missingId = UUID.randomUUID();

        assertThrows(IllegalArgumentException.class, () -> ClientDao.update(missingId, changes));
    }

    @Test
    void givenExistingClient_whenDelete_thenRemoved() {
        Company company = createCompany();
        Client client = createClient(company);

        ClientDao.delete(client.getId());

        try (Session session = sessionFactory.openSession()) {
            assertNull(session.find(Client.class, client.getId()));
        }
    }

    @Test
    void givenMissingId_whenDelete_thenThrows() {
        UUID missingId = UUID.randomUUID();
        assertThrows(IllegalArgumentException.class, () -> ClientDao.delete(missingId));
    }

    private static Client createClient(Company company) {
        Client client = Client.builder()
                .company(company)
                .name("Клиент ООД")
                .eik("900000009")
                .address("София")
                .phone("0888888888")
                .build();
        ClientDao.create(client);
        return client;
    }

    private static Company createCompany() {
        Company company = Company.builder()
                .name("Компания ЕООД")
                .eik("100000001")
                .address("София, бул. Тотлебен 35")
                .build();
        CompanyDao.create(company);
        return company;
    }
}
