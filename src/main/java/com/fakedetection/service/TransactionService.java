package com.fakedetection.service;

import com.fakedetection.dto.AddTransactionRequest;
import com.fakedetection.dto.UpdateTransactionRequest;
import com.fakedetection.entity.Transaction;
import com.fakedetection.entity.User;
import com.fakedetection.exception.ResourceNotFoundException;
import com.fakedetection.repository.TransactionRepository;
import com.fakedetection.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            UserRepository userRepository
    ) {
        this.transactionRepository = transactionRepository;
        this.userRepository = userRepository;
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

        Transaction transaction =
                getTransactionById(id);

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

        Transaction transaction =
                getTransactionById(id);

        transactionRepository.delete(transaction);
    }
}
