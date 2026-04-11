package br.com.gammonsistemas.payment_service.consumer;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import br.com.gammonsistemas.payment_service.entity.Payment;
import br.com.gammonsistemas.payment_service.event.OrderCreatedEvent;
import br.com.gammonsistemas.payment_service.event.PaymentProcessedEvent;
import br.com.gammonsistemas.payment_service.service.PaymentService;

@Component
public class PaymentConsumer {

    private final PaymentService service;
    private final KafkaTemplate<String, PaymentProcessedEvent> kafkaTemplate;

    public PaymentConsumer(PaymentService service,
            KafkaTemplate<String, PaymentProcessedEvent> kafkaTemplate) {
        this.service = service;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "order.created", groupId = "payment-group")
    public void consume(OrderCreatedEvent event) {

        System.out.println("📥 Evento recebido: " + event.orderId());

        Payment payment = service.processPayment(event);

        PaymentProcessedEvent output = new PaymentProcessedEvent(
                payment.getOrderId(),
                payment.getStatus(),
                payment.getProcessedAt());

        kafkaTemplate.send("payment.processed", payment.getOrderId(), output);

        System.out.println("📤 Evento enviado: " + payment.getStatus());
    }
}
