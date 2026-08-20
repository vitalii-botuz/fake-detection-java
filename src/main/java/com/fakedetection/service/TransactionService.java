package com.fakedetection.service;

import com.fakedetection.dto.AddTransactionRequest;
import com.fakedetection.dto.PaymentRequest;
import com.fakedetection.dto.UpdateTransactionRequest;
import com.fakedetection.entity.Transaction;
import com.fakedetection.entity.User;
import com.fakedetection.exception.ResourceNotFoundException;
import com.fakedetection.repository.TransactionRepository;
import com.fakedetection.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final SubscriptionService subscriptionService;
    private final LiqPayService liqPayService;

    public TransactionService(
            TransactionRepository transactionRepository,
            UserRepository userRepository,
            SubscriptionService subscriptionService,
            LiqPayService liqPayService
    ) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
        this.subscriptionService = subscriptionService;
        this.liqPayService = liqPayService;
    }

    public List<Transaction> getTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(Integer id) {
        return transactionRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Transaction not found"
                        )
                );
    }

    public List<Transaction> getTransactionsByUserId(
            Integer userId
    ) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found");
        }

        return transactionRepository.findByUserId(userId);
    }

    public Transaction addTransaction(
            AddTransactionRequest request
    ) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("No user found")
                );

        Transaction transaction = new Transaction();

        transaction.setUser(user);
        transaction.setOrderId(request.orderId());
        transaction.setAmount(request.amount());
        transaction.setCurrency(request.currency());
        transaction.setStatus(request.status());
        transaction.setDescription(request.description());
        transaction.setCard(request.card());

        return transactionRepository.save(transaction);
    }

    public Transaction updateTransaction(
            Integer id,
            UpdateTransactionRequest request
    ) {
        Transaction transaction = getTransactionById(id);

        if (request.orderId() != null) {
            transaction.setOrderId(request.orderId());
        }

        if (request.amount() != null) {
            transaction.setAmount(request.amount());
        }

        if (request.currency() != null) {
            transaction.setCurrency(request.currency());
        }

        if (request.status() != null) {
            transaction.setStatus(request.status());
        }

        if (request.description() != null) {
            transaction.setDescription(request.description());
        }

        if (request.card() != null) {
            transaction.setCard(request.card());
        }

        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Integer id) {
        Transaction transaction = getTransactionById(id);

        transactionRepository.delete(transaction);
    }

    public boolean processPayment(PaymentRequest request) {

        User user = userRepository.findById(request.userId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found")
                );

        validatePaymentData(request);

        Integer orderId = getNextOrderId();

        String status = liqPayService.processPayment(
                request.amount().toString(),
                request.currency(),
                request.description(),
                orderId,
                request.card(),
                request.cardExpMonth(),
                request.cardExpYear()
        );

        Transaction transaction = new Transaction();

        transaction.setUser(user);
        transaction.setOrderId(orderId);
        transaction.setAmount(request.amount());
        transaction.setCurrency(request.currency());
        transaction.setStatus(status);
        transaction.setDescription(request.description());
        transaction.setCard(request.card());

        transactionRepository.save(transaction);

        if ("success".equalsIgnoreCase(status)) {

            LocalDateTime startDate = LocalDateTime.now();
            LocalDateTime endDate = startDate.plusDays(30);

            subscriptionService.addSubscription(
                    new com.fakedetection.dto.AddSubscriptionRequest(
                            request.userId(),
                            startDate,
                            endDate
                    )
            );

            return true;
        }

        return false;
    }

    private Integer getNextOrderId() {
        return transactionRepository.findMaxOrderId()
                .orElse(0) + 1;
    }

    private void validatePaymentData(
            PaymentRequest request
    ) {
        BigDecimal amount = request.amount();

        if (amount == null ||
                amount.compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Invalid amount."
            );
        }

        if (request.currency() == null ||
                request.currency().length() != 3) {

            throw new IllegalArgumentException(
                    "Invalid currency. Currency must be exactly 3 characters long."
            );
        }

        if (request.description() == null ||
                request.description().trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "Invalid description. Description cannot be empty."
            );
        }

        if (request.card() == null ||
                !request.card().matches("\\d{13,19}")) {

            throw new IllegalArgumentException(
                    "Invalid card number."
            );
        }

        if (request.cardExpMonth() == null ||
                !request.cardExpMonth().matches("^(0[1-9]|1[0-2])$")) {

            throw new IllegalArgumentException(
                    "Invalid card expiration month. Must be in 'MM' format (01-12)."
            );
        }

        if (request.cardExpYear() == null ||
                !request.cardExpYear().matches("^[0-9]{2}$")) {

            throw new IllegalArgumentException(
                    "Invalid card expiration year. Must be in 'YY' format."
            );
        }
    }
}