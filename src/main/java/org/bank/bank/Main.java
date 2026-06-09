package org.bank.bank;

import org.bank.bank.config.DatabaseInitializer;
import org.bank.bank.config.HibernateUtil;
import org.bank.bank.entity.AccountId;
import org.bank.bank.service.BankingService;
import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== HIBERNATE BANKING SYSTEM ===\n");

        // Инициализация тестовых данных
        DatabaseInitializer.initTestData();

        BankingService bankingService = new BankingService(HibernateUtil.getSessionFactory());

        // Демонстрация N+1 проблемы
        System.out.println("\n" + "=".repeat(50));
        System.out.println("1. N+1 PROBLEM DEMONSTRATION");
        System.out.println("=".repeat(50));
        bankingService.demonstrateNPlusOneProblem();

        // Решение с JOIN FETCH
        System.out.println("\n" + "=".repeat(50));
        System.out.println("2. SOLUTION WITH JOIN FETCH");
        System.out.println("=".repeat(50));
        bankingService.demonstrateSolutionWithJoinFetch();

        // Транзакция с блокировкой
        System.out.println("\n" + "=".repeat(50));
        System.out.println("3. TRANSACTION WITH PESSIMISTIC LOCK");
        System.out.println("=".repeat(50));

        try {
            AccountId fromId = new AccountId("ACC001", "BR001");
            AccountId toId = new AccountId("ACC002", "BR001");

            System.out.println("Before transfer - From balance: " + bankingService.getAccountBalance(fromId));
            System.out.println("Before transfer - To balance: " + bankingService.getAccountBalance(toId));

            bankingService.transferWithPessimisticLock(fromId, toId, new BigDecimal("100.00"));

            System.out.println("After transfer - From balance: " + bankingService.getAccountBalance(fromId));
            System.out.println("After transfer - To balance: " + bankingService.getAccountBalance(toId));
        } catch (Exception e) {
            System.err.println("Transfer failed: " + e.getMessage());
        }

        // Выписка по счету
        System.out.println("\n" + "=".repeat(50));
        System.out.println("4. ACCOUNT STATEMENT");
        System.out.println("=".repeat(50));
        bankingService.printAccountStatement(new AccountId("ACC001", "BR001"));

        HibernateUtil.shutdown();
        System.out.println("\n=== APPLICATION FINISHED ===");
    }
}