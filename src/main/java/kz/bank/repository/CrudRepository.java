package kz.bank.repository;

import java.util.List;
import java.util.Optional;

public interface CrudRepository<T, ID> {
    T create(T t);
    Optional<T> findById(ID id);
    List<T> findAll();
    T update(T t);
    void deleteById(ID id);

    default boolean existsById(ID id) {
        return findById(id).isPresent();
    }
}
