package br.com.gammonsistemas.payment_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.gammonsistemas.payment_service.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, String> {
}