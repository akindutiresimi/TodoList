package com.data.repositories;

import com.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.lang.ScopedValue;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);

}
