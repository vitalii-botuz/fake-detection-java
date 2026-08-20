package com.fakedetection.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class LiqPayService {

    private final String publicKey;
    private final String privateKey;
    private final String apiUrl;

    private final ObjectMapper objectMapper;
    private final RestClient restClient;

    public LiqPayService(
            @Value("${liqpay.public-key}") String publicKey,
            @Value("${liqpay.private-key}") String privateKey,
            @Value("${liqpay.api-url}") String apiUrl,
            ObjectMapper objectMapper
    ) {
        this.publicKey = publicKey;
        this.privateKey = privateKey;
        this.apiUrl = apiUrl;
        this.objectMapper = objectMapper;
        this.restClient = RestClient.create();
    }

    public String processPayment(
            String amount,
            String currency,
            String description,
            Integer orderId,
            String card,
            String cardExpMonth,
            String cardExpYear
    ) {

        Map<String, Object> payment = new LinkedHashMap<>();

        payment.put("version", 3);
        payment.put("public_key", publicKey);
        payment.put("action", "pay");
        payment.put("amount", amount);
        payment.put("currency", currency);
        payment.put("description", description);
        payment.put("order_id", orderId);
        payment.put("card", card);
        payment.put("card_exp_month", cardExpMonth);
        payment.put("card_exp_year", cardExpYear);

        try {
            String jsonData = objectMapper.writeValueAsString(payment);

            String data = Base64.getEncoder()
                    .encodeToString(
                            jsonData.getBytes(StandardCharsets.UTF_8)
                    );

            String signature = generateSignature(data);

            MultiValueMap<String, String> formData =
                    new LinkedMultiValueMap<>();

            formData.add("data", data);
            formData.add("signature", signature);

            Map<?, ?> response = restClient
                    .post()
                    .uri(apiUrl)
                    .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                    .body(formData)
                    .retrieve()
                    .body(Map.class);

            if (response == null) {
                throw new IllegalStateException(
                        "Empty response from LiqPay"
                );
            }

            Object status = response.get("status");

            return status != null
                    ? status.toString()
                    : "unknown";

        } catch (Exception e) {
            throw new IllegalStateException(
                    "LiqPay payment failed",
                    e
            );
        }
    }

    private String generateSignature(String data) {

        String signString =
                privateKey + data + privateKey;

        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-1");

            byte[] hash =
                    digest.digest(
                            signString.getBytes(StandardCharsets.UTF_8)
                    );

            return Base64.getEncoder()
                    .encodeToString(hash);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Unable to generate LiqPay signature",
                    e
            );
        }
    }
}