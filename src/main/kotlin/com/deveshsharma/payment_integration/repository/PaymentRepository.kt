package com.deveshsharma.payment_integration.repository


import com.deveshsharma.payment_integration.entity.Payment
import org.springframework.data.jpa.repository.JpaRepository

interface PaymentRepository : JpaRepository<Payment, Long> {
    fun findByStripePaymentIntentId(
        paymentIntentId: String
    ): Payment?
}