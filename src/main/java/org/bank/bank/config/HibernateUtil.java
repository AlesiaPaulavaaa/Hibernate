package org.bank.bank.config;

import org.bank.bank.entity.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    private static final SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Customer.class)
                    .addAnnotatedClass(Account.class)
                    .addAnnotatedClass(AccountId.class)
                    .addAnnotatedClass(BankTransaction.class)
                    .addAnnotatedClass(Vehicle.class)
                    .addAnnotatedClass(Car.class)
                    .addAnnotatedClass(Truck.class)
                    .addAnnotatedClass(Address.class)
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Initial SessionFactory creation failed: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}