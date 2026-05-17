package com.tw.readit.Repository;

import com.tw.readit.model.Subscription;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionRepository extends MongoRepository<Subscription, String> {
    Subscription findByUserIDAndSubscribeTo(String userID, String subscribeTo);

    Subscription findFirstByUserIDAndSubscribeTo(String userID, String subscribeTo);
}
