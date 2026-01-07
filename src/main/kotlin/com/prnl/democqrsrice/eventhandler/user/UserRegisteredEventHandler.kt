package com.prnl.democqrsrice.eventhandler.user

import com.prnl.democqrsrice.event.user.UserRegisteredEvent
import com.prnl.democqrsrice.projection.user.UserReadModel
import org.springframework.stereotype.Component

@Component
class UserRegisteredEventHandler {

    fun handle(event: UserRegisteredEvent) {
        // Yahan future me MongoDB read model save hoga

        val readModel = UserReadModel(
            userId = event.userId,
            name = event.name,
            email = event.email
        )

        // abhi sirf concept
        println("User read model created: $readModel")
    }
}
