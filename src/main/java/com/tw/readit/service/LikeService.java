package com.tw.readit.service;

import com.tw.readit.Repository.LikeRepository;
import com.tw.readit.Repository.PostRepository;
import com.tw.readit.model.Like;
import com.tw.readit.model.Post;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Service;

@Service
public class LikeService {
    private final LikeRepository likeRepository;
    private final PostRepository postRepository;
    private final MongoTemplate mongoTemplate;
    public LikeService(LikeRepository likeRepository, PostRepository postRepository, MongoTemplate mongoTemplate) {
        this.likeRepository = likeRepository;
        this.postRepository = postRepository;
        this.mongoTemplate = mongoTemplate;
    }

    public String like(String postID, String userID) {
        Like like = new Like(null,  userID, postID);
        Like saved = likeRepository.save(like);

        incrementLikes(postID, 1);

        return saved.id();
    }

    public void incrementLikes(String postId, int by) {

        Query query = new Query(
                Criteria.where("_id").is(postId)
        );

        Update update = new Update()
                .inc("likes", by);

        mongoTemplate.updateFirst(
                query,
                update,
                Post.class
        );
    }

    public void unlike(String postID, String userID) {
        Like like = likeRepository.findByPostIDAndUserID(postID, userID);
        likeRepository.delete(like);
        incrementLikes(postID, -1);
    }
}
