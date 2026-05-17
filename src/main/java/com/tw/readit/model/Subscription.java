package com.tw.readit.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "subscriptions")
public record Subscription (
        @Id
        String id,
        String userID,
        String subscribeTo
){
}
