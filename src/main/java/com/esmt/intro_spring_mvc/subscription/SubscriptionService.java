package com.esmt.intro_spring_mvc.subscription;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionService {
    private final SubscriptionRepository subscriptionRepository;
    public SubscriptionService(SubscriptionRepository repository) {
        this.subscriptionRepository = repository;
    }

    // -
    public Subscription create(Subscription subscription) {
        return this.subscriptionRepository.save(subscription);
    }

    // -
    public List<Subscription> getAll() {
        return this.subscriptionRepository.findAll();
    }
}
