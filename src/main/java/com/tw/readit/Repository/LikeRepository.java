package com.tw.readit.Repository;

import com.tw.readit.model.Like;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface LikeRepository extends MongoRepository<Like, String> {

    Like findByPostIDAndUserID(String postID, String userID);
}
