package com.fintechx.domain;

import com.fintechx.application.dto.PaymentDTO;

public interface PaymentService {
    PaymentDTO processPayment(PaymentDTO paymentDTO);
}