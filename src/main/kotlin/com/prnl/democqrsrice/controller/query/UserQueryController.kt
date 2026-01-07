package com.prnl.democqrsrice.controller.query

import com.prnl.democqrsrice.dto.response.UserResponse
import com.prnl.democqrsrice.query.user.GetUserByEmailQuery
import com.prnl.democqrsrice.queryhandler.user.GetUserByEmailQueryHandler
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/users")
class UserQueryController(
    private val getUserByEmailQueryHandler: GetUserByEmailQueryHandler
) {

    @GetMapping("/by-email")
    fun getUserByEmail(
        @RequestParam email: String
    ): UserResponse {

        // ✅ Create query object (DO NOT inject)
        val query = GetUserByEmailQuery(email)

        // ✅ Delegate to Query Handler
        val user = getUserByEmailQueryHandler.handle(query)

        // ✅ Map Read Model → API Response
        return UserResponse(
            id = user.userId,
            name = user.name,
            email = user.email
        )
    }
}
