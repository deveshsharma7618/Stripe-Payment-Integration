package com.deveshsharma.payment_integration.controller

import com.deveshsharma.payment_integration.dto.CreatePaymentRequest
import com.deveshsharma.payment_integration.dto.CreatePaymentResponse
import com.deveshsharma.payment_integration.entity.Payment
import com.deveshsharma.payment_integration.service.PaymentService
import org.springframework.web.bind.annotation.RestController
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import jakarta.validation.Valid
import org.springframework.web.bind.annotation.GetMapping

@RestController
@RequestMapping("/payments")
class PaymentController(
    private val paymentService: PaymentService
) {
    @PostMapping("/create")
    fun createPayment(
        @Valid
        @RequestBody request: CreatePaymentRequest
    ): CreatePaymentResponse {
        return paymentService.createPayment(request)
    }

    @GetMapping("/health")
    fun getAllPayments(): List<Payment> {
        return paymentService.getAllPayments()
    }

}