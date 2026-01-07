package com.prnl.democqrsrice.eventstore

import java.time.Instant

data class StoredEvent(
    val aggregateId: String,
    val aggregateType: String,
    val eventType: String,
    val eventData: Any,
    val occurredAt: Instant
)
