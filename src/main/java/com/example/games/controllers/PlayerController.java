package com.example.games.controllers;

import com.example.games.model.Player;
import com.example.games.services.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.io.*;

@RestController
@RequestMapping("/player")
@CrossOrigin(origins = "http://localhost:3000")
public class PlayerController {
    @Autowired
    PlayerService playerService;

    @GetMapping
    public List<Player> getPlayers(){
        return playerService.getPlayers();
    }
    @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable String id) throws IOException {
        Player player = playerService.getPlayerById(id);
        File file = new File("C:\\Users\\Indhu Prakash\\SpringBoot\\scorecard\\assets\\"+player.getId()+".txt");
        try {
            // Ensure directory exists
            file.getParentFile().mkdirs();

            boolean created = file.createNewFile();
            if(created){
                FileWriter writer = new FileWriter(file);
                writer.write(String.valueOf(player));
                writer.flush();
                writer.close();
            }
            System.out.println("Created: " + created);
        } catch (IOException e) {
            throw new RuntimeException("Error creating file: " + e.getMessage(), e);
        }
        return player;
    }
    @PostMapping
    public String postPlayer(@RequestBody Player player){
        return playerService.postPlayer(player);
    }
    @PutMapping("/{id}")
    public String putPlayer(@PathVariable String id, @RequestBody Player player){
        return playerService.putPlayer(id, player);
    }
    @DeleteMapping
    public String deletePlayers(){
        return playerService.deletePlayers();
    }
    @DeleteMapping("/{id}")
    public String deletePlayerById(@PathVariable String id){
        return playerService.deletePlayerById(id);
    }
}
