package com.prnl.democqrsrice.eventstore

import com.prnl.democqrsrice.event.user.UserRegisteredEvent
import org.springframework.stereotype.Component
import java.time.Instant

@Component
class MongoEventStore {

    private val events = mutableListOf<StoredEvent>()

    fun append(
        aggregateId: String,
        aggregateType: String,
        event: Any
    ) {
        val storedEvent = StoredEvent(
            aggregateId = aggregateId,
            aggregateType = aggregateType,
            eventType = event::class.simpleName!!,
            eventData = event,
            occurredAt = Instant.now()
        )

        // MongoDB me save hoga (abhi in-memory)
        events.add(storedEvent)
    }

    fun getEventsByAggregateId(aggregateId: String): List<StoredEvent> {
        return events.filter { it.aggregateId == aggregateId }
    }
}
