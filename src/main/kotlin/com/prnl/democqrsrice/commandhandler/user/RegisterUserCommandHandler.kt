package com.prnl.democqrsrice.commandhandler.user

import com.prnl.democqrsrice.command.user.RegisterUserCommand
import com.prnl.democqrsrice.aggregate.UserAggregate
import com.prnl.democqrsrice.eventstore.MongoEventStore
import org.springframework.stereotype.Component

@Component
class RegisterUserCommandHandler(
    private val userAggregate: UserAggregate,
    private val eventStore: MongoEventStore
) {

    fun handle(command: RegisterUserCommand) {

        // 1. Ask aggregate to process command
        val event = userAggregate.registerUser(
            name = command.name,
            email = command.email,
            rawPassword = command.password   //
        )

        // 2. Store event
        eventStore.append(
            aggregateId = event.userId,
            aggregateType = "User",
            event = event
        )
    }
}
