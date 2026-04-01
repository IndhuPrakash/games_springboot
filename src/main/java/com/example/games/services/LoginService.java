package com.example.games.services;

import com.example.games.dto.UserRes;
import com.example.games.model.Users;
import com.example.games.repository.UserRepo;
import com.example.games.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {
    @Autowired
    private UserRepo userRepo;

    @Autowired
    private JwtUtil jwtUtil;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public Users getUser(String id){
        return userRepo.get(id);
    }

    public UserRes getUserByIdAndPassword(String id, String password) {
        Users user = userRepo.get(id);
        if(user != null && passwordEncoder.matches(password, user.getPassword())){
            user.setPassword(null);
            String token = jwtUtil.generateToken(id);
            return new UserRes(
                    user.getId(),
                    user.getName(),
                    user.getPhoneNo(),
                    user.getUserName(),
                    token
            );
        }else{
            return null;
        }
    }

    public Users register(Users user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepo.save(user);
        return userRepo.get(user.getId());
    }
}
