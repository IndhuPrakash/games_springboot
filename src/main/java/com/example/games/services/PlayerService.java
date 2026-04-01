package com.example.games.services;
import com.example.games.model.Player;
import com.example.games.repository.MysqlRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    MysqlRepo mysqlRepo;

    public List<Player> getPlayers(){
        return mysqlRepo.findAll();
    }

    public Player getPlayerById(String id){

        return mysqlRepo.findById(id).orElse(new Player());
    }

    public String postPlayer(Player player){
        if (player==null || player.getId() == null || player.getId().isEmpty()) {
            throw new IllegalArgumentException("Player ID must be provided");
        }
        mysqlRepo.save(player);
        return "Created Successfully....";
    }
    public String putPlayer(String id, Player player){
        mysqlRepo.save(player);
        return "Created Successfully....";
    }


    public String deletePlayers(){
        mysqlRepo.deleteAll();
        return "All Record Deleted Successfully.....";
    }

    public String deletePlayerById(String id){
        mysqlRepo.deleteById(id);
        return "Id "+id+" Deleted Successfully";
    }

}
