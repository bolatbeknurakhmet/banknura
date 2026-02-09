package kz.bank.service;

import kz.bank.domain.BankAccount;
import kz.bank.domain.Customer;

import java.util.*;
import java.util.stream.Collectors;

public class DataPool {
    private final List<Customer> customers = new ArrayList<>();
    private final List<BankAccount> accounts = new ArrayList<>();

    public void cacheCustomers(List<Customer> list){ customers.clear(); customers.addAll(list); }
    public void cacheAccounts(List<BankAccount> list){ accounts.clear(); accounts.addAll(list); }

    public List<Customer> searchCustomers(String q){
        return customers.stream()
                .filter(c -> c.getFullName().toLowerCase().contains(q.toLowerCase())) // lambda ✅
                .collect(Collectors.toList());
    }

    public List<BankAccount> sortAccountsByBalanceDesc(){
        return accounts.stream()
                .sorted((a,b) -> b.getBalance().compareTo(a.getBalance())) // lambda ✅
                .toList();
    }
}
