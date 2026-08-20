package com.fakedetection.service;

import com.fakedetection.dto.AddSubscriptionRequest;
import com.fakedetection.dto.UpdateSubscriptionRequest;
import com.fakedetection.entity.Subscription;
import com.fakedetection.entity.User;
import com.fakedetection.exception.ResourceNotFoundException;
import com.fakedetection.repository.SubscriptionRepository;
import com.fakedetection.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;

    public SubscriptionService(
            SubscriptionRepository subscriptionRepository,
            UserRepository userRepository
    ) {
        this.subscriptionRepository = subscriptionRepository;
        this.userRepository = userRepository;
    }

    public List<Subscription> getSubscriptions() {
        return subscriptionRepository.findAll();
    }

    public Subscription getSubscriptionById(Integer id) {
        return subscriptionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Subscription not found"
                        )
                );
    }

    public List<Subscription> getSubscriptionsByUserId(Integer userId) {

        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }

        return subscriptionRepository.findByUserId(userId);
    }

    public Subscription addSubscription(
            AddSubscriptionRequest request
    ) {

        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("No user found")
                );

        Subscription subscription = new Subscription();

        subscription.setUser(user);
        subscription.setStartDate(request.startDate());
        subscription.setEndDate(request.endDate());

        return subscriptionRepository.save(subscription);
    }

    public Subscription updateSubscription(
            Integer id,
            UpdateSubscriptionRequest request
    ) {

        Subscription subscription =
                getSubscriptionById(id);

        if (request.startDate() != null) {
            subscription.setStartDate(request.startDate());
        }

        if (request.endDate() != null) {
            subscription.setEndDate(request.endDate());
        }

        return subscriptionRepository.save(subscription);
    }

    public void deleteSubscription(Integer id) {

        Subscription subscription =
                getSubscriptionById(id);

        subscriptionRepository.delete(subscription);
    }
}