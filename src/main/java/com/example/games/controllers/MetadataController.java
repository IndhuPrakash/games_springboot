package com.example.games.controllers;

import com.example.games.services.MetadataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/metadata")
public class MetadataController {
    @Autowired
    MetadataService metadataService;

    @GetMapping("")
    public List<Map<String, Object>> get(){
        return metadataService.getMetadata();
    }

    @GetMapping("/{id}")
    public Optional<Map<String, Object>> getById(@PathVariable String id){
        return metadataService.getMetadataById(id);
    }

    @PostMapping("")
    public String create(@RequestBody Map<String, Object> entity){
        return metadataService.postMetadata(entity);
    }

    @PutMapping("/{id}")
    public String update(@RequestBody Map<String, Object> entity, @PathVariable String id){
        return metadataService.putMetadata(id, entity);
    }

    @DeleteMapping("")
    public String DeleteMetadata(){
        return metadataService.deleteMetadata();
    }

    @DeleteMapping("/{id}")
    public String DeleteMetadata(@PathVariable String id){
        return metadataService.deleteMetadataById(id);
    }
}
