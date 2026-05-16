package com.tw.readit.dto;

public record CreatePostResponse(
        boolean success,
        String insertedId
) {}
