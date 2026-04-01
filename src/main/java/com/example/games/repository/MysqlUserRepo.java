package com.example.games.repository;

import com.example.games.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MysqlUserRepo extends JpaRepository<Users, String> {
}
