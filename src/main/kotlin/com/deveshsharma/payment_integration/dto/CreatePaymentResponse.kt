package com.deveshsharma.payment_integration.dto

data class CreatePaymentResponse(
    val clientSecret: String,
    val paymentIntentId: String,
)