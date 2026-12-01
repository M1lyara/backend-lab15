package com.packt.cardatabase.domain;

import java.util.Optional;
import org.springframework.data.repository.CrudRepository;

public interface OwnerRepository extends CrudRepository<Owner, Long> {
    
    // Метод для поиска владельца по имени (используется в OwnerRepositoryTest)
    Optional<Owner> findByFirstname(String firstName);
}