package com.fakedetection.security;

import org.springframework.stereotype.Component;

@Component
public class CardValidator {

    public boolean isValid(String cardNumber) {

        if (cardNumber == null || cardNumber.isBlank()) {
            return false;
        }

        String card = cardNumber.replaceAll("\\s+", "");

        if (!card.matches("\\d+")) {
            return false;
        }

        if (card.length() < 12 || card.length() > 19) {
            return false;
        }

        return passesLuhnCheck(card);
    }

    private boolean passesLuhnCheck(String card) {

        int sum = 0;
        boolean doubleDigit = false;

        for (int i = card.length() - 1; i >= 0; i--) {

            int digit =
                    Character.getNumericValue(card.charAt(i));

            if (doubleDigit) {
                digit *= 2;

                if (digit > 9) {
                    digit -= 9;
                }
            }

            sum += digit;
            doubleDigit = !doubleDigit;
        }

        return sum % 10 == 0;
    }
}