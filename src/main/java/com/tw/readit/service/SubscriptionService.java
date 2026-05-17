package com.tw.readit.service;

import com.tw.readit.Repository.SubscriptionRepository;
import com.tw.readit.model.Subscription;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public String subscribe(String userID, String subscribeTo) {
        Subscription subscription = new Subscription(null, userID, subscribeTo);
        Subscription saved = subscriptionRepository.save(subscription);
        return saved.id();
    }

    public void  unSubscribe(String userID, String unSubscribeTo) {
        Subscription subscription = subscriptionRepository.findFirstByUserIDAndSubscribeTo(userID, unSubscribeTo);
        subscriptionRepository.delete(subscription);
    }
}
