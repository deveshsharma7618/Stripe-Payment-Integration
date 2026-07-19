package com.deveshsharma.payment_integration.controller

import com.deveshsharma.payment_integration.config.StripeProperties
import com.deveshsharma.payment_integration.entity.PaymentStatus
import com.deveshsharma.payment_integration.repository.PaymentRepository
import com.deveshsharma.payment_integration.service.PaymentService
import com.stripe.model.PaymentIntent
import com.stripe.net.Webhook
import org.slf4j.LoggerFactory
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestHeader
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/webhooks")
class StripeWebhookController(
    private val paymentService: PaymentService,
    private val stripeProperties: StripeProperties,
    private val paymentRepository: PaymentRepository
){

    private val logger = LoggerFactory.getLogger(StripeWebhookController::class.java.name)

    @PostMapping("/stripe")
    fun handleWebhook(
        @RequestBody payload: String,
        @RequestHeader("Stripe-Signature")
        signature: String

    ) {
        logger.info("Webhook received")

        logger.info("Payload: {}", payload)
        logger.info("Signature: {}", signature)

        val event = Webhook.constructEvent(
            payload,
            signature,
            stripeProperties.webhookSecret
        )

        val paymentIntent =
            event.dataObjectDeserializer
                .`object`
                .orElse(null) as? PaymentIntent

        val payment = paymentRepository
            .findByStripePaymentIntentId(
                paymentIntent?.id ?: throw IllegalArgumentException("Payment intent id is null")
            )


        when(event.type) {
            "payment_intent.succeeded" -> {
                if (payment?.status != PaymentStatus.SUCCEEDED) {
                    payment?.status = PaymentStatus.SUCCEEDED
                    paymentRepository.save(payment!!)
                }
            }
            "payment_intent.payment_failed" -> {
                if (payment?.status != PaymentStatus.FAILED) {
                    payment?.status = PaymentStatus.FAILED
                    paymentRepository.save(payment!!)
                }
            }
            "payment_intent.cancelled" -> {
                if (payment?.status != PaymentStatus.CANCELLED) {
                    payment?.status = PaymentStatus.CANCELLED
                    paymentRepository.save(payment!!)
                }
            }
        }

        logger.info("Payment status: {}", payment?.status)
    }
}