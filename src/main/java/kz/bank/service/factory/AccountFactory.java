package kz.bank.service.factory;

import kz.bank.domain.BankAccount;

import java.util.UUID;

public class AccountFactory {
    public static BankAccount createForCustomer(Long customerId) { // Factory ✅
        String iban = "KZ" + UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        return new BankAccount.Builder()
                .customerId(customerId)
                .iban(iban)
                .build();
    }
}
