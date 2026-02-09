package kz.bank.repository;

import kz.bank.domain.Customer;
import java.util.Optional;

public interface CustomerRepository extends CrudRepository<Customer, Long> {
    Optional<Customer> findByPhone(String phone);
}
