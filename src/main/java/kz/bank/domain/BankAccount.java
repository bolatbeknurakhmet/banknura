package kz.bank.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class BankAccount {
    public enum Status { ACTIVE, FROZEN, CLOSED }

    private Long id;
    private Long customerId;
    private String iban;
    private BigDecimal balance;
    private Status status;

    private BankAccount(Builder b) {
        this.id = b.id;
        this.customerId = b.customerId;
        this.iban = b.iban;
        this.balance = b.balance;
        this.status = b.status;
    }

    public static class Builder {
        private Long id;
        private Long customerId;
        private String iban;
        private BigDecimal balance = BigDecimal.ZERO;
        private Status status = Status.ACTIVE;

        public Builder customerId(Long v){ this.customerId = v; return this; }
        public Builder iban(String v){ this.iban = v; return this; }
        public Builder balance(BigDecimal v){ this.balance = v; return this; }
        public Builder status(Status v){ this.status = v; return this; }
        public Builder id(Long v){ this.id = v; return this; }

        public BankAccount build(){ return new BankAccount(this); }
    }

    public Long getId(){ return id; }
    public Long getCustomerId(){ return customerId; }
    public String getIban(){ return iban; }
    public BigDecimal getBalance(){ return balance; }
    public Status getStatus(){ return status; }

    public void setStatus(Status status){ this.status = status; }
    public void setBalance(BigDecimal balance){ this.balance = balance; }

    @Override public String toString() {
        return "BankAccount{id=" + id + ", customerId=" + customerId + ", iban='" + iban +
                "', balance=" + balance + ", status=" + status + "}";
    }
    @Override public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof BankAccount a)) return false;
        return Objects.equals(id, a.id);
    }
    @Override public int hashCode(){ return Objects.hash(id); }
}
