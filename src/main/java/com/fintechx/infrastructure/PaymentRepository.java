package com.fintechx.infrastructure;

import com.fintechx.application.dto.PaymentDTO;

public interface PaymentRepository {
    PaymentDTO save(PaymentDTO paymentDTO);
}