package com.tw.readit.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document(collection = "posts")
public record Post(
        @Id
        String id,
        String title,
        String body,
        String userID,
        String username,
        Instant timestamp,
        int likes
) {
}
