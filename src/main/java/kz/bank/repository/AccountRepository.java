package kz.bank.repository;

import kz.bank.domain.BankAccount;
import java.util.List;
import java.util.Optional;

public interface AccountRepository extends CrudRepository<BankAccount, Long> {
    Optional<BankAccount> findByIban(String iban);
    List<BankAccount> findByCustomerId(Long customerId);
}
