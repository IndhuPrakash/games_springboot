package com.example.games.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UserRes {
    private String id;
    private String name;
    private String phoneNo;
    private String userName;
    private String token;

    public UserRes() {

    }
}
