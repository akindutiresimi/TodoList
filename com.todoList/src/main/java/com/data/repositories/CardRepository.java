package com.data.repositories;

import com.data.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface CardRepository extends MongoRepository<User, String> {
}
