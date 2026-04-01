package com.example.games.controllers;

import com.example.games.model.Users;
import com.example.games.services.UserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/userRole")
public class UserRoleController {
    @Autowired
    UserRoleService userRoleService;

    @GetMapping("/api/user/{id}")
    public List<Users> getUsers(@PathVariable String id) {
        return userRoleService.getUsers();
    }
}
