package com.tw.readit.Repository;

import com.tw.readit.dto.CreatePostRequest;
import com.tw.readit.model.Post;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends MongoRepository<Post, String> {
    List<Post> findByUserID(String userID);

    List<Post> findByUsername(String username);

    Post findPostById(String id);

}
