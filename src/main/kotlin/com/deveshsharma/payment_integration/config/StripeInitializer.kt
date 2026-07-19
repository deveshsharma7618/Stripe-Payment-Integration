package com.deveshsharma.payment_integration.config

import com.stripe.Stripe
import jakarta.annotation.PostConstruct
import org.springframework.stereotype.Component

@Component
class StripeInitializer(
    private val stripeProperties: StripeProperties
) {

    @PostConstruct
    fun initialize() {
        Stripe.apiKey = stripeProperties.secretKey
    }
}