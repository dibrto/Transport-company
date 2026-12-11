package org.informatics.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.informatics.configuration.SessionFactoryUtil;
import org.informatics.entity.Company;

import java.util.UUID;

public class CompanyDao {
    // static methods only: no instances, and coverage ignores a private empty constructor
    private CompanyDao() {}

    public static void create(Company company) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(company);
            transaction.commit();
        }
    }

    public static void update(UUID id, Company company) {
        try (Session session = SessionFactoryUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();

            Company existing = session.find(Company.class, id);
            if (existing == null) {
                throw new IllegalArgumentException("Company with id '" + id + "' not found");
            }

            existing.setName(company.getName());
            existing.setEik(company.getEik());
            existing.setAddress(company.getAddress());

            transaction.commit();
        }
    }
}
