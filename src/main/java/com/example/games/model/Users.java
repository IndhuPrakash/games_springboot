package com.example.games.model;

import lombok.Data;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.*;

@Data
@DynamoDbBean
public class Users {

    private String docType;
    private String id;
    private String name;
    private String password;
    private String phoneNo;
    private String userName;
    private String[] allowedScreen;

    @DynamoDbSortKey
    @DynamoDbAttribute("_id")
    public String getId() {
        return id;
    }

    // Partition key (primary key) for DynamoDB
    @DynamoDbPartitionKey
    @DynamoDbAttribute("docType")
    public String getDocType() {
        return docType;
    }

    @DynamoDbAttribute("name")
    public String getName() {
        return name;
    }

    @DynamoDbAttribute("password")
    public String getPassword() {
        return password;
    }

    @DynamoDbAttribute("phoneNo")
    public String getPhoneNo() {
        return phoneNo;
    }

    @DynamoDbAttribute("userName")
    public String getUserName() {
        return userName;
    }
    @DynamoDbAttribute("allowedScreen")
    public String[] getAllowedScreen() {
        return allowedScreen;
    }
}
