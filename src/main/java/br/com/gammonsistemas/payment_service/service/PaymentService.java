package br.com.gammonsistemas.payment_service.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import br.com.gammonsistemas.payment_service.entity.Payment;
import br.com.gammonsistemas.payment_service.event.OrderCreatedEvent;
import br.com.gammonsistemas.payment_service.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment processPayment(OrderCreatedEvent event) {

        // Simulação simples
        boolean approved = Math.random() > 0.2;

        Payment payment = new Payment();
        payment.setOrderId(event.orderId());
        payment.setStatus(approved ? "APPROVED" : "FAILED");
        payment.setProcessedAt(LocalDateTime.now());

        return repository.save(payment);
    }
}
