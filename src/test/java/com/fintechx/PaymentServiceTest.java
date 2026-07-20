package com.fintechx;

import com.fintechx.application.dto.PaymentDTO;
import com.fintechx.domain.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class PaymentServiceTest {

    @Autowired
    private PaymentService paymentService;

    @Test
    void testProcessPayment() {
        PaymentDTO paymentDTO = new PaymentDTO("1", "100", "USD", "PENDING");
        PaymentDTO processedPayment = paymentService.processPayment(paymentDTO);
        assertEquals(paymentDTO, processedPayment);
    }
}