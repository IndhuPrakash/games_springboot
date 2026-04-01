package com.example.games.services;

import com.example.games.repository.MongoRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MetadataService {

        @Autowired
        MongoRepo mongoRepo;

        public List<Map<String, Object>> getMetadata(){
            return mongoRepo.findAll();
        }

        public Optional<Map<String,Object>> getMetadataById(String id){
            return mongoRepo.findById(id);
        }

        public String postMetadata(Map<String,Object> entity){
            mongoRepo.save(entity);
            return "Created Successfully....";
        }

        public String putMetadata(String id, Map<String,Object> entity){
            mongoRepo.save(entity);
            return "Created Successfully....";
        }

        public String deleteMetadata(){
            mongoRepo.deleteAll();
            return "All Record Deleted Successfully.....";
        }

        public String deleteMetadataById(String id){
            mongoRepo.deleteById(id);
            return "Id "+id+" Deleted Successfully";
        }
}
