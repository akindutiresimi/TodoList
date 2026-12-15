package com.data.repositories;

import com.data.models.Board;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface WorkspaceRepository extends MongoRepository<Board, String> {
}
