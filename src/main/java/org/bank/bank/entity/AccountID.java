package org.bank.bank.entity;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class AccountId implements Serializable {
    private String accountNumber;
    private String branchCode;

    public AccountId() {}

    public AccountId(String accountNumber, String branchCode) {
        this.accountNumber = accountNumber;
        this.branchCode = branchCode;
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getBranchCode() { return branchCode; }
    public void setBranchCode(String branchCode) { this.branchCode = branchCode; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AccountId that = (AccountId) o;
        return Objects.equals(accountNumber, that.accountNumber) &&
                Objects.equals(branchCode, that.branchCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber, branchCode);
    }

    @Override
    public String toString() {
        return branchCode + "-" + accountNumber;
    }
}