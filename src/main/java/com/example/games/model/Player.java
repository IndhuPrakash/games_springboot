package com.example.games.model;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
public class Player {
    @Id
    private String id;

    @Embedded
    private Details details;

    @Embeddable
    private static class Details {
        private String name;
        private Integer age;
        private String team;
        private String role;

        public void setTeam(String team) {
            this.team = team;
        }

        public void setRole(String role) {
            this.role = role;
        }

        public void setName(String name) {
            this.name = name;
        }

        public void setAge(Integer age) {
            this.age = age;
        }

        public String getTeam() {
            return team;
        }

        public String getName() {
            return name;
        }

        public Integer getAge() {
            return age;
        }

        public String getRole() {
            return role;
        }
    }

    public String getId() {
        return id;
    }

    public Details getDetails() {
        return details;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setDetails(Details details) {
        this.details = details;
    }
}
