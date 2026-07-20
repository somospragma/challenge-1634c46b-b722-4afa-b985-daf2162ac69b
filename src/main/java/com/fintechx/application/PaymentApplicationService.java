package com.fintechx.application;

import com.fintechx.application.dto.PaymentDTO;
import com.fintechx.domain.PaymentService;
import com.fintechx.infrastructure.PaymentRepository;
import org.springframework.stereotype.Service;

@Service
public class PaymentApplicationService implements PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentApplicationService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    @Override
    public PaymentDTO processPayment(PaymentDTO paymentDTO) {
        // Lógica de aplicación para procesar el pago
        // Por simplicidad, se devuelve el mismo DTO
        return paymentDTO;
    }
}