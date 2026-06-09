package org.bank.bank.repository;

import org.bank.bank.entity.Account;
import org.bank.bank.entity.AccountId;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import jakarta.persistence.LockModeType;
import java.math.BigDecimal;
import java.util.List;

public class AccountRepository {
    private final SessionFactory sessionFactory;

    public AccountRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public Account findById(AccountId id) {
        try (Session session = sessionFactory.openSession()) {
            return session.get(Account.class, id);
        }
    }

    // Правильный pessimistic lock с LockModeType
    public Account findByIdWithPessimisticLock(AccountId id) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Account.class, id, LockModeType.PESSIMISTIC_WRITE);
        }
    }

    public Account findByIdWithTransactions(AccountId id) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT a FROM Account a LEFT JOIN FETCH a.transactions WHERE a.id = :id";
            return session.createQuery(hql, Account.class)
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    public List<Account> findByCustomerId(String customerId) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "FROM Account a WHERE a.customer.id = :customerId";
            return session.createQuery(hql, Account.class)
                    .setParameter("customerId", customerId)
                    .getResultList();
        }
    }

    public BigDecimal getTotalBalanceByCustomer(String customerId) {
        try (Session session = sessionFactory.openSession()) {
            String hql = "SELECT SUM(a.balance) FROM Account a WHERE a.customer.id = :customerId";
            return session.createQuery(hql, BigDecimal.class)
                    .setParameter("customerId", customerId)
                    .uniqueResult();
        }
    }
}