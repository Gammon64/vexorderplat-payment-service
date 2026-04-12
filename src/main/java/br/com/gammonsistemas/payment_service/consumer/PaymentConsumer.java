package br.com.gammonsistemas.payment_service.consumer;

import java.time.LocalDateTime;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import br.com.gammonsistemas.payment_service.entity.Payment;
import br.com.gammonsistemas.payment_service.entity.ProcessedEvent;
import br.com.gammonsistemas.payment_service.event.OrderCreatedEvent;
import br.com.gammonsistemas.payment_service.event.PaymentProcessedEvent;
import br.com.gammonsistemas.payment_service.repository.ProcessedEventRepository;
import br.com.gammonsistemas.payment_service.service.PaymentService;

@Component
public class PaymentConsumer {
    private static final Logger log = LoggerFactory.getLogger(PaymentConsumer.class);

    private final PaymentService service;
    private final ProcessedEventRepository processedEventRepository;
    private final KafkaTemplate<String, PaymentProcessedEvent> kafkaTemplate;

    public PaymentConsumer(PaymentService service,
            ProcessedEventRepository processedEventRepository,
            KafkaTemplate<String, PaymentProcessedEvent> kafkaTemplate) {
        this.service = service;
        this.processedEventRepository = processedEventRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "order.created", groupId = "payment-group")
    public void consume(OrderCreatedEvent event) {

        log.debug("📥 Evento recebido: " + event.orderId());

        // Idempotência
        if (processedEventRepository.existsById(event.orderId())) {
            log.warn("⚠️ Evento já processado: " + event.orderId());
            return;
        }

        Payment payment = service.processPayment(event);

        processedEventRepository.save(new ProcessedEvent(event.orderId(), LocalDateTime.now()));

        PaymentProcessedEvent output = new PaymentProcessedEvent(
                payment.getOrderId(),
                payment.getStatus(),
                payment.getProcessedAt());

        kafkaTemplate.send("payment.processed", payment.getOrderId(), output);

        log.debug("📤 Evento enviado: " + payment.getStatus());
    }
}
