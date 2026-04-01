package com.example.games.repository;

import com.example.games.model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MysqlRepo extends JpaRepository<Player, String> {
}
