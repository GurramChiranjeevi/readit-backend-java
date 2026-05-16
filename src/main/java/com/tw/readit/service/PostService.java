package com.tw.readit.service;

import com.tw.readit.Repository.PostRepository;
import com.tw.readit.dto.CreatePostRequest;
import com.tw.readit.model.Post;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class PostService {
    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public String create(CreatePostRequest payload, String userID) {
        Post post = new Post(null, payload.title(), payload.body(), userID, "default username", Instant.now(), 0);

        Post saved = postRepository.save(post);

        return saved.id();
    }

    public void delete(String postID) {
        Post post = postRepository.findPostById(postID);
         postRepository.delete(post);
    }
}
