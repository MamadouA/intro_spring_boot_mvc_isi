package com.esmt.intro_spring_mvc.subscription;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionApi {
    private SubscriptionService subscriptionService;

    public SubscriptionApi(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/create")
    public Subscription create(@RequestBody Subscription newSubscription) {
        return subscriptionService.create(newSubscription);
    }

    @GetMapping("/all")
    public List<Subscription> findAll() {
        return subscriptionService.getAll();
    }
}
