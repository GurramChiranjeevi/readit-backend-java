package com.tw.readit.controller;

import com.tw.readit.dto.CreatePostRequest;
import com.tw.readit.dto.CreatePostResponse;
import com.tw.readit.dto.DeletePostRequest;
import com.tw.readit.service.PostService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/post")
public class PostController {
    private final PostService postService;
    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping("/create")
    public ResponseEntity<CreatePostResponse> createPost(@CookieValue(name = "userID", defaultValue = "0") String userID,
                                                         @RequestBody CreatePostRequest payload) {
         String id = postService.create(payload, userID);

         return  ResponseEntity.ok(
                 new CreatePostResponse(true, id)
         );
    }

    @PostMapping("/delete")
    public ResponseEntity<String> deletePost(@RequestBody DeletePostRequest payload) {
        System.out.println("hello");
        String postID = payload.postID();

        if(postID == null || postID.trim() == "") {
            return (ResponseEntity<String>) ResponseEntity.status(400);
        }
        postService.delete(postID);
        return  ResponseEntity.ok("post deleted successfully");
    }
}
