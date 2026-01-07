package com.prnl.democqrsrice.event.user

import java.time.Instant

/**
 * Event = something that already happened
 * Immutable by design
 */
data class UserRegisteredEvent(
    val userId: String,
    val name: String,
    val email: String,
    val passwordHash: String,
    val occurredAt: Instant = Instant.now()
)
