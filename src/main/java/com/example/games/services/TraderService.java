package com.example.games.services;

import com.example.games.model.Trader;
import com.example.games.repository.TraderRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TraderService {

    @Autowired
    public TraderRepo traderRepo;

    public Trader registerTrader(Trader trader){
        return traderRepo.save(trader);
    }
    public Trader getTraderByEmail(String email){
        return traderRepo.findByEmail(email);
    }

    public List<Trader> getAllTraders(){
        return traderRepo.findAllByOrderByIdDesc();
    }

    public void updateTrader(Trader trader){
        traderRepo.save(trader);
    }
}
