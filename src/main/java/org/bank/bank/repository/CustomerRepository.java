package org.bank.bank.repository;

import org.bank.bank.entity.Customer;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import jakarta.persistence.criteria.*;

import java.util.List;

public class CustomerRepository {
    private final SessionFactory sessionFactory;

    public CustomerRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void save(Customer customer) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.persist(customer);
            session.getTransaction().commit();
        }
    }

    public Customer findById(String id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Customer.class, id);
        }
    }


    public Customer findByEmailHQL(String email) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Customer c WHERE c.email = :email";
            return session.createQuery(hql, Customer.class)
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }


    public void demonstrateNPlusOneProblem() {
        System.out.println("\n N+1 PROBLEM");
        try (Session session = sessionFactory.openSession()) {
            List<Customer> customers = session.createQuery("FROM Customer", Customer.class).getResultList();

            for (Customer customer : customers) {
                System.out.println("Customer: " + customer.getFirstName());
                int accountCount = customer.getAccounts().size();
                System.out.println("  Accounts: " + accountCount);
            }
        }
    }


    public List<Customer> findAllWithAccountsJoinFetch() {
        System.out.println("\n SOLVING N+1 WITH JOIN FETCH ");
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT DISTINCT c FROM Customer c LEFT JOIN FETCH c.accounts";
            return session.createQuery(hql, Customer.class).getResultList();
        }
    }

    // Criteria API
    public List<Customer> findByCriteria(String firstName, String lastName, String city) {
        try (Session session = sessionFactory.openSession()) {
            CriteriaBuilder cb = session.getCriteriaBuilder();
            CriteriaQuery<Customer> cr = cb.createQuery(Customer.class);
            Root<Customer> root = cr.from(Customer.class);

            Predicate[] predicates = new Predicate[3];
            int index = 0;

            if (firstName != null && !firstName.isEmpty()) {
                predicates[index++] = cb.like(root.get("firstName"), "%" + firstName + "%");
            }

            if (lastName != null && !lastName.isEmpty()) {
                predicates[index++] = cb.like(root.get("lastName"), "%" + lastName + "%");
            }

            if (city != null && !city.isEmpty()) {
                predicates[index++] = cb.equal(root.get("homeAddress").get("city"), city);
            }

            if (index > 0) {
                cr.select(root).where(cb.and(predicates));
            }

            return session.createQuery(cr).getResultList();
        }
    }
}