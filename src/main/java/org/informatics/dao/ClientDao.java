package org.informatics.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.informatics.configuration.SessionFactoryUtil;
import org.informatics.entity.Client;

import java.util.UUID;

public class ClientDao {
    // static methods only: no instances, and coverage ignores a private empty constructor
    private ClientDao() {}

    public static void create(Client client) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(client);
            transaction.commit();
        }
    }

    public static void update(UUID id, Client client) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            Client existing = findOrThrow(session, id);

            existing.setName(client.getName());
            existing.setEik(client.getEik());
            existing.setAddress(client.getAddress());
            existing.setPhone(client.getPhone());

            transaction.commit();
        }
    }

    public static void delete(UUID id) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            session.remove(findOrThrow(session, id));
            transaction.commit();
        }
    }

    private static Client findOrThrow(Session session, UUID id) {
        Client existing = session.find(Client.class, id);
        if (existing == null) {
            throw new IllegalArgumentException("Client with id " + id + " does not exist");
        }

        return existing;
    }
}
