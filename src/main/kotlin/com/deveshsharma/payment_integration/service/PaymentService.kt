package com.deveshsharma.payment_integration.service

import com.deveshsharma.payment_integration.dto.CreatePaymentRequest
import com.deveshsharma.payment_integration.dto.CreatePaymentResponse
import com.deveshsharma.payment_integration.entity.Payment
import com.deveshsharma.payment_integration.entity.PaymentStatus
import com.deveshsharma.payment_integration.exception.PaymentException
import com.deveshsharma.payment_integration.repository.PaymentRepository
import com.stripe.exception.StripeException
import com.stripe.model.PaymentIntent
import com.stripe.net.RequestOptions
import com.stripe.param.PaymentIntentCreateParams
import jakarta.transaction.Transactional
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class PaymentService(
    private val paymentRepository: PaymentRepository
) {
    private val logger = LoggerFactory.getLogger(PaymentService::class.java)

    @Transactional
    fun createPayment(
        request: CreatePaymentRequest
    ): CreatePaymentResponse {
        logger.info("Creating payment for amount={}", request.amount)
        if (request.amount < 100) {
            throw IllegalArgumentException(
                "Minimum payment is ₹1"
            )
        }

        val automaticPaymentMethods =
            PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                .setEnabled(true)
                .setAllowRedirects(
                    PaymentIntentCreateParams.AutomaticPaymentMethods.AllowRedirects.NEVER
                )
                .build()

        val params = PaymentIntentCreateParams.builder()
            .setAmount(request.amount)
            .setCurrency("inr")
            .setAutomaticPaymentMethods(automaticPaymentMethods)
            .build()

        val requestOptions = RequestOptions.builder()
            .setIdempotencyKey(request.idempotencyKey)
            .build()


        try {
            logger.info("Creating payment intent with params: {}", params)
            val paymentIntent = PaymentIntent.create(params, requestOptions)

            val payment = Payment(
                stripePaymentIntentId = paymentIntent.id,
                amount = request.amount,
                currency = request.currency,
                status = PaymentStatus.PENDING
            )

            paymentRepository.save(payment)

            return CreatePaymentResponse(
                clientSecret = paymentIntent.clientSecret!!,
                paymentIntentId = paymentIntent.id
            )

        } catch (ex: StripeException) {
            logger.error(
                "Stripe payment creation failed", ex)
            throw PaymentException("Unable to create payment.")
        }
    }

    fun getAllPayments(): List<Payment> {
        return paymentRepository.findAll()
    }

}