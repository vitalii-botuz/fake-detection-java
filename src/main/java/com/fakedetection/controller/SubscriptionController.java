package com.fakedetection.controller;

import com.fakedetection.dto.AddSubscriptionRequest;
import com.fakedetection.dto.UpdateSubscriptionRequest;
import com.fakedetection.entity.Subscription;
import com.fakedetection.service.SubscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(
            SubscriptionService subscriptionService
    ) {
        this.subscriptionService = subscriptionService;
    }

    @GetMapping
    public ResponseEntity<List<Subscription>> getSubscriptions() {
        return ResponseEntity.ok(
                subscriptionService.getSubscriptions()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subscription> getSubscriptionById(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                subscriptionService.getSubscriptionById(id)
        );
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<Subscription>> getSubscriptionsByUserId(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                subscriptionService.getSubscriptionsByUserId(id)
        );
    }

    @PostMapping
    public ResponseEntity<Subscription> addSubscription(
            @RequestBody AddSubscriptionRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(subscriptionService.addSubscription(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subscription> updateSubscription(
            @PathVariable Integer id,
            @RequestBody UpdateSubscriptionRequest request
    ) {
        return ResponseEntity.ok(
                subscriptionService.updateSubscription(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubscription(
            @PathVariable Integer id
    ) {
        subscriptionService.deleteSubscription(id);

        return ResponseEntity.noContent().build();
    }
}