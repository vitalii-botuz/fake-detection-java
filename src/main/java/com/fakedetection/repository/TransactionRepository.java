package com.fakedetection.repository;

import com.fakedetection.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface TransactionRepository
        extends JpaRepository<Transaction, Integer> {

    List<Transaction> findByUserId(Integer userId);

    Optional<Transaction> findTopByOrderByOrderIdDesc();

    @Query("SELECT MAX(t.orderId) FROM Transaction t")
    Optional<Integer> findMaxOrderId();
}