package com.example.games.repository;

import com.example.games.model.Users;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.Key;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.enhanced.dynamodb.model.QueryConditional;

import java.util.List;

@Repository
public class UserRepo {
    final DynamoDbTable<Users> userTable;
    private static final String DOC_TYPE = "loginUser";

    public UserRepo(DynamoDbEnhancedClient enhancedClient){
        this.userTable = enhancedClient.table("user_access", TableSchema.fromBean(Users.class));
    }

    public Users get(String id){
        Key key = Key.builder()
                .partitionValue(DOC_TYPE)
                .sortValue(id)
                .build();
        return userTable.getItem(key);
    }
    // Save user
    public void save(Users user) {
        user.setDocType(DOC_TYPE);
        userTable.putItem(user);
    }
}
