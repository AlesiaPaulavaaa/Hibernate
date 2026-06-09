package org.bank.bank.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Setter
@Getter
@Entity
@Table(name = "transactions")
public class BankTransaction {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "account_number", referencedColumnName = "accountNumber"),
            @JoinColumn(name = "branch_code", referencedColumnName = "branchCode")
    })
    private Account account;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status = TransactionStatus.PENDING;

    private String description;
    private String referenceNumber;

    @Version
    private Long version;

    private LocalDateTime createdAt;
    private LocalDateTime completedAt;

    public BankTransaction() {
        this.id = UUID.randomUUID().toString();
        this.createdAt = LocalDateTime.now();
        this.referenceNumber = generateReferenceNumber();
    }

    public BankTransaction(BigDecimal amount, TransactionType type, String description) {
        this();
        this.amount = amount;
        this.type = type;
        this.description = description;
    }

    private String generateReferenceNumber() {
        return "TXN-" + System.currentTimeMillis() + "-" +
                UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public void complete() {
        this.status = TransactionStatus.COMPLETED;
        this.completedAt = LocalDateTime.now();
    }

    public void fail(String reason) {
        this.status = TransactionStatus.FAILED;
        this.description = reason;
        this.completedAt = LocalDateTime.now();
    }


}