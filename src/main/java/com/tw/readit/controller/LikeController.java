package com.tw.readit.controller;

import com.tw.readit.dto.CreateLikeRequest;
import com.tw.readit.service.LikeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/like")
public class LikeController {
    private final LikeService likeService;

    public LikeController(LikeService likeService) {
        this.likeService = likeService;
    }
    @PostMapping
    public ResponseEntity<String> like(@RequestBody CreateLikeRequest payload) {
        String likeID = likeService.like(payload.postID(), payload.userID());
        return ResponseEntity.ok("liked successfully");
    }

    @PostMapping("/unlike")
    public  ResponseEntity<String > unlike(@RequestBody CreateLikeRequest payload ){
        likeService.unlike(payload.postID(), payload.userID());

        return ResponseEntity.ok("unliked successfuly");
    }
}
