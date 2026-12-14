package org.informatics.dao;

import org.hibernate.Session;
import org.informatics.entity.Client;
import org.informatics.entity.Company;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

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

    // every client needs a saved company (FK)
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
