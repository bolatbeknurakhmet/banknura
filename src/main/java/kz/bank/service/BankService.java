package kz.bank.service;

import kz.bank.domain.BankAccount;
import kz.bank.domain.Customer;

import java.math.BigDecimal;
import java.util.List;

public interface BankService {
    Customer createCustomer(String fullName, String phone);
    BankAccount openAccount(Long customerId);
    BankAccount deposit(String iban, BigDecimal amount);
    BankAccount withdraw(String iban, BigDecimal amount);
    void transfer(String fromIban, String toIban, BigDecimal amount);

    List<Customer> customers();
    List<BankAccount> accountsByCustomer(Long customerId);
}
