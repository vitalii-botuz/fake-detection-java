package com.fakedetection.repository;

import com.fakedetection.entity.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubscriptionRepository
        extends JpaRepository<Subscription, Integer> {

    List<Subscription> findByUserId(Integer userId);
}