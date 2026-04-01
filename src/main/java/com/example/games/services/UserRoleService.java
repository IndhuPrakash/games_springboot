package com.example.games.services;
import com.example.games.model.Users;
import com.example.games.repository.MysqlUserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserRoleService {

    @Autowired
    MysqlUserRepo mysqlRepo;

    public List<Users> getUsers(){
        return mysqlRepo.findAll();
    }

    public Users getUserById(String id){
        return mysqlRepo.findById(id).orElse(new Users());
    }

    public String postPlayer(Users user){
        if (user==null || user.getId() == null || user.getId().isEmpty()) {
            throw new IllegalArgumentException("user ID must be provided");
        }
        mysqlRepo.save(user);
        return "Created Successfully....";
    }
    public String putPlayer(String id, Users user){
        mysqlRepo.save(user);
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
