package com.example.games.controllers;

import com.example.games.model.Trader;
import com.example.games.services.TraderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/trading/traders")
public class TraderController {

    @Autowired
    public TraderService traderService;

    @RequestMapping(value = "/register", method = RequestMethod.POST, consumes = "application/json")
    public ResponseEntity<?> registerTrader(@RequestBody Trader newTrader){
        Trader trader = traderService.getTraderByEmail(newTrader.getEmail());
        if(trader!=null && trader.getId() != null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Trader already exists");
        }
        Trader savedTrader = traderService.registerTrader(newTrader);
        return ResponseEntity.status(201).body(savedTrader);
    }

    @RequestMapping(value="/all", method = RequestMethod.GET, consumes = "application/json")
    public List<Trader> getAllTraders(){
        return traderService.getAllTraders();
    }

    @RequestMapping(method = RequestMethod.GET, consumes = "application/json")
    public ResponseEntity<?> getTradersByEmail(@RequestParam("email") String email){
        System.out.println(email);
        Trader trader = traderService.getTraderByEmail(email);
        if(trader != null && trader.getEmail() != null){
            return ResponseEntity.status(HttpStatus.OK).body(trader);
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No data found");
        }
    }

    @RequestMapping(method = RequestMethod.PUT, consumes = "application/json")
    @ResponseStatus(HttpStatus.OK)
    public void updateTrader(@RequestBody Trader trader){
        traderService.updateTrader(trader);
    }

    @RequestMapping(method = RequestMethod.PUT)
    @ResponseStatus(HttpStatus.OK)
    public void addMoney(@RequestParam("email") String email, @RequestBody Map<String, Double> body){
        Trader trader = traderService.getTraderByEmail(email);
        if(trader != null) {
            trader.setBalance(trader.getBalance() + body.get("money"));
            traderService.updateTrader(trader);
        }
    }
}
