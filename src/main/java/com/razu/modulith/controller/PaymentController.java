package com.razu.modulith.controller;

import com.razu.modulith.request.PaymentRequest;
import com.razu.modulith.services.PaymentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author razu ahmmed
 */

@RestController
@RequestMapping("/api/v1/payment/")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("pay")
    public String pay(@RequestBody PaymentRequest paymentRequest) {
        return paymentService.payment(paymentRequest);
    }
}