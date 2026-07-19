package com.deveshsharma.payment_integration

import com.deveshsharma.payment_integration.config.StripeProperties
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication

@SpringBootApplication
@EnableConfigurationProperties(StripeProperties::class)
class PaymentIntegrationApplication

fun main(args: Array<String>) {
	runApplication<PaymentIntegrationApplication>(*args)
}
