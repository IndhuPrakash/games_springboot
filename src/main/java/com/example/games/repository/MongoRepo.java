package com.example.games.repository;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Map;

@Repository
public interface MongoRepo extends MongoRepository<Map<String, Object>, String> {
}
