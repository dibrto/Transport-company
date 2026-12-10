package org.informatics;

import org.informatics.dao.CompanyDao;
import org.informatics.entity.Company;

public class Main {
    public static void main(String[] args) {
        Company company = new Company();
        company.setName("Компания ЕООД");
        company.setEik("100000001");
        company.setAddress("София, ж.к. Люлин 10");
        CompanyDao.create(company);
    }
}
