package com.deveshsharma.payment_integration.dto

import jakarta.validation.constraints.Positive

data class CreatePaymentRequest(
    @field:Positive
    val amount: Long,
    val idempotencyKey: String,
    val currency: String = "inr"
)