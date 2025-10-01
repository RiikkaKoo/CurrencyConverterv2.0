package dao;

import entity.CurrencyType;
import jakarta.persistence.EntityManager;

import java.util.*;

public class CurrencyDao {

    public void persist(CurrencyType currencyType) {
        EntityManager em = datasource.MariaDBJpaConnection.getInstance();
        em.getTransaction().begin();
        em.persist(currencyType);
        em.getTransaction().commit();
    }

    public CurrencyType find(int id) {
        EntityManager em = datasource.MariaDBJpaConnection.getInstance();
        CurrencyType currency = em.find(CurrencyType.class, id);
        return currency;
    }

    public double getRate(String abbreviation) {
        double rate = 0;
        System.out.println("Find rate for " + abbreviation);
        try {
            EntityManager em = datasource.MariaDBJpaConnection.getInstance();
            List<CurrencyType> currencies = em.createQuery("select ct from CurrencyType ct").getResultList();
            for (CurrencyType currencyType : currencies) {
                if (currencyType.getAbbrevation().equals(abbreviation)) {
                    rate = currencyType.getRateToEur();
                }
            }
        } catch (Exception e) {
            System.out.println("Data not found.");
        }
        return rate;
    }

    public String getName(String abbreviation) {
        String name = "";
        System.out.println("Find rate for " + abbreviation);
        try {
            EntityManager em = datasource.MariaDBJpaConnection.getInstance();
            List<CurrencyType> currencies = em.createQuery("select ct from CurrencyType ct").getResultList();
            for (CurrencyType currencyType : currencies) {
                if (currencyType.getAbbrevation().equals(abbreviation)) {
                    name = currencyType.getName();
                }
            }
        } catch (Exception e) {
            System.out.println("Data not found.");
        }
        return name;
    }

    public List<CurrencyType> findAll(){
            EntityManager em = datasource.MariaDBJpaConnection.getInstance();
            List<CurrencyType> currencies = em.createQuery("select ct from CurrencyType ct").getResultList();
            return currencies;
    }

    public CurrencyType findByAbbreviation(String abb) {
        try {
            EntityManager em = datasource.MariaDBJpaConnection.getInstance();
            CurrencyType currency = em.createQuery("select ct from CurrencyType ct WHERE ct.abbreviation = :ctAbb",
                            CurrencyType.class)
                    .setParameter("ctAbb", abb)
                    .getSingleResult();
            return currency;
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Data not found.");
            return null;
        }
    }

    public void update(CurrencyType currencyType) {
        EntityManager em = datasource.MariaDBJpaConnection.getInstance();
        em.getTransaction().begin();
        em.merge(currencyType);
        em.getTransaction().commit();
    }

    public void delete(CurrencyType currencyType) {
        EntityManager em = datasource.MariaDBJpaConnection.getInstance();
        em.getTransaction().begin();
        em.remove(currencyType);
        em.getTransaction().commit();
    }
}
