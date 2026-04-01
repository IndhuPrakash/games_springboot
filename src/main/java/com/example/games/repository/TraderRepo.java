package com.example.games.repository;

import com.example.games.model.Trader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TraderRepo extends JpaRepository<Trader, String> {
    Trader findByEmail(String email);
    List<Trader> findAllByOrderByIdDesc();
}
