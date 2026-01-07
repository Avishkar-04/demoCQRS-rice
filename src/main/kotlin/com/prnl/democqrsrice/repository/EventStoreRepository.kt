package com.prnl.democqrsrice.repository

import com.prnl.democqrsrice.eventstore.StoredEvent

interface EventStoreRepository {

    fun save(event: StoredEvent)

    fun findByAggregateId(aggregateId: String): List<StoredEvent>
}
