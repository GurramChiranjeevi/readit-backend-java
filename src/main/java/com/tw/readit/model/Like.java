package com.tw.readit.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "likes")
public record Like(
        @Id
        String id,
        String userID,
        String postID
) { };
