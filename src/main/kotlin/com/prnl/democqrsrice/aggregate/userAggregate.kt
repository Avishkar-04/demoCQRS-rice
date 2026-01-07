package com.prnl.democqrsrice.aggregate

import com.prnl.democqrsrice.event.user.UserRegisteredEvent
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class UserAggregate {

    fun registerUser(
        name: String,
        email: String,
        rawPassword: String
    ): UserRegisteredEvent {

        // 🔒 Business rules
        if (name.isBlank()) {
            throw IllegalArgumentException("Name cannot be blank")
        }

        if (email.isBlank()) {
            throw IllegalArgumentException("Email cannot be blank")
        }

        if (rawPassword.length < 6) {
            throw IllegalArgumentException("Password too short")
        }

        // ✅ If rules pass → create EVENT
        return UserRegisteredEvent(
            userId = UUID.randomUUID().toString(),
            name = name,
            email = email,
            passwordHash = hashPassword(rawPassword)
        )
    }

    private fun hashPassword(password: String): String {
        // ⚠️ Temporary (later Spring Security BCrypt)
        return password.reversed()
    }
}
