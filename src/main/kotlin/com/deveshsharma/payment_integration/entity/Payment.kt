package com.deveshsharma.payment_integration.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table
import java.time.Instant

@Entity
@Table(name = "payment")
class Payment(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long = 0,
    @Column(nullable = false, unique = true)
    var stripePaymentIntentId: String,
    @Column(nullable = false)
    var amount: Long,

    @Column(nullable = false)
    var currency: String,

    @Enumerated(EnumType.STRING)
    var status: PaymentStatus,

    @Column(nullable = false)
    var createdAt: Instant = Instant.now()
)

