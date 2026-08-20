package com.fakedetection.controller;

import com.fakedetection.dto.AddTransactionRequest;
import com.fakedetection.dto.PaymentRequest;
import com.fakedetection.dto.UpdateTransactionRequest;
import com.fakedetection.entity.Transaction;
import com.fakedetection.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(
            TransactionService transactionService
    ) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<List<Transaction>> getTransactions() {
        return ResponseEntity.ok(
                transactionService.getTransactions()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                transactionService.getTransactionById(id)
        );
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<List<Transaction>> getTransactionsByUserId(
            @PathVariable Integer id
    ) {
        return ResponseEntity.ok(
                transactionService.getTransactionsByUserId(id)
        );
    }

    @PostMapping
    public ResponseEntity<Transaction> addTransaction(
            @RequestBody AddTransactionRequest request
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(transactionService.addTransaction(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateTransaction(
            @PathVariable Integer id,
            @RequestBody UpdateTransactionRequest request
    ) {
        return ResponseEntity.ok(
                transactionService.updateTransaction(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(
            @PathVariable Integer id
    ) {
        transactionService.deleteTransaction(id);

        return ResponseEntity.noContent().build();
    }

    @PostMapping("/payment")
    public ResponseEntity<?> processPayment(
            @Valid @RequestBody PaymentRequest request
    ) {

        boolean success =
                transactionService.processPayment(request);

        if (success) {
            return ResponseEntity.ok(
                    java.util.Map.of(
                            "success", true,
                            "message", "Payment successful"
                    )
            );
        }

        return ResponseEntity.ok(
                java.util.Map.of(
                        "success", false,
                        "message", "Failed to process payment"
                )
        );
    }
}