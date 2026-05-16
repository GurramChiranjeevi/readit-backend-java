package com.tw.readit.dto;


public record CreatePostRequest(
        String title,
        String body
) {};