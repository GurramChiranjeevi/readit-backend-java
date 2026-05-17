package com.tw.readit.controller;

import com.tw.readit.dto.createSubscribeRequest;
import com.tw.readit.dto.createUnSubscribeRequest;
import com.tw.readit.service.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SubscriptionController {
    private final SubscriptionService subscriptionService;
    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("subscribe")
    public ResponseEntity<String> subscribe(@RequestBody createSubscribeRequest payload) {
        subscriptionService.subscribe(payload.userID(), payload.subscribeTo());
        return ResponseEntity.ok("subscribed to %s".formatted(payload.subscribeTo()));
    }

    @PostMapping("unsubscribe")
    public ResponseEntity<String> unSubscribe(@RequestBody createUnSubscribeRequest payload) {
        subscriptionService.unSubscribe(payload.userID(), payload.unSubscribeTo());
        return ResponseEntity.ok("unsubscribed to %s".formatted(payload.unSubscribeTo()));
    }
}
