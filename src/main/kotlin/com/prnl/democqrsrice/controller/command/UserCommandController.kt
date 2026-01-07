package com.prnl.democqrsrice.controller.command

import com.prnl.democqrsrice.command.user.RegisterUserCommand
import com.prnl.democqrsrice.dto.request.RegisterUserRequest
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/commands/users")
class UserCommandController {

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    fun registerUser(
        @RequestBody request: RegisterUserRequest
    ) {

        val command = RegisterUserCommand(
            name = request.name,
            email = request.email,
            password = request.password
        )

        // TODO: send command to CommandHandler
    }
}
