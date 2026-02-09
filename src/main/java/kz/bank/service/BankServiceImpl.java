package kz.bank.service;

import kz.bank.domain.BankAccount;
import kz.bank.domain.Customer;
import kz.bank.exception.*;
import kz.bank.repository.AccountRepository;
import kz.bank.repository.CustomerRepository;
import kz.bank.service.factory.AccountFactory;
import kz.bank.util.Validators;

import java.math.BigDecimal;
import java.util.List;

public class BankServiceImpl implements BankService {
    private final CustomerRepository customerRepo;
    private final AccountRepository accountRepo;
    private final DataPool pool;

    public BankServiceImpl(CustomerRepository customerRepo, AccountRepository accountRepo, DataPool pool) {
        this.customerRepo = customerRepo;
        this.accountRepo = accountRepo;
        this.pool = pool;
    }

    @Override
    public Customer createCustomer(String fullName, String phone) {
        Validators.notBlank(fullName, "fullName");
        Validators.notBlank(phone, "phone");
        if (customerRepo.findByPhone(phone).isPresent()) {
            throw new InvalidInputException("Phone already exists");
        }
        Customer created = customerRepo.create(new Customer(null, fullName, phone));
        pool.cacheCustomers(customerRepo.findAll());
        return created;
    }

    @Override
    public BankAccount openAccount(Long customerId) {
        if (!customerRepo.existsById(customerId)) throw new NotFoundException("Customer not found");
        BankAccount acc = AccountFactory.createForCustomer(customerId);
        BankAccount created = accountRepo.create(acc);
        return created;
    }

    @Override
    public BankAccount deposit(String iban, BigDecimal amount) {
        Validators.positive(amount, "amount");
        BankAccount acc = accountRepo.findByIban(iban).orElseThrow(() -> new NotFoundException("Account not found"));
        acc.setBalance(acc.getBalance().add(amount));
        return accountRepo.update(acc);
    }

    @Override
    public BankAccount withdraw(String iban, BigDecimal amount) {
        Validators.positive(amount, "amount");
        BankAccount acc = accountRepo.findByIban(iban).orElseThrow(() -> new NotFoundException("Account not found"));
        if (acc.getBalance().compareTo(amount) < 0) throw new InsufficientFundsException("Not enough balance");
        acc.setBalance(acc.getBalance().subtract(amount));
        return accountRepo.update(acc);
    }

    @Override
    public void transfer(String fromIban, String toIban, BigDecimal amount) {
        Validators.positive(amount, "amount");
        BankAccount from = withdraw(fromIban, amount);
        deposit(toIban, amount);
    }

    @Override public List<Customer> customers() { return customerRepo.findAll(); }

    @Override public List<BankAccount> accountsByCustomer(Long customerId) {
        return accountRepo.findByCustomerId(customerId);
    }
}
