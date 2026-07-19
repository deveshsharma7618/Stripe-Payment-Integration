package com.deveshsharma.payment_integration.exception

import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(PaymentException::class)
    fun handlePaymentException(
        ex: PaymentException
    ): ResponseEntity<Map<String, String>> {
        return ResponseEntity.badRequest().body(
            mapOf(
                "message" to ex.message!!
            )
        )
    }
}