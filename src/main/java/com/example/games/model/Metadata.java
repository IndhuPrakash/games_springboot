package com.example.games.model;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Map;

@Data
@Document(collection = "Metadata")
public class Metadata {
    @Id
    private String id;
    private Map<String, Object> details;
}
