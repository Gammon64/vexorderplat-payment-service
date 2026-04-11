package br.com.gammonsistemas.payment_service.event;

import java.time.LocalDateTime;

public record PaymentProcessedEvent(
        String orderId,
        String status, // APPROVED, FAILED
        LocalDateTime processedAt) {
}
