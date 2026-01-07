package com.prnl.democqrsrice.queryhandler.user

import com.prnl.democqrsrice.query.user.GetUserByEmailQuery
import com.prnl.democqrsrice.repository.UserReadRepository
import com.prnl.democqrsrice.projection.user.UserReadModel
import org.springframework.stereotype.Component

@Component
class GetUserByEmailQueryHandler(
    private val userReadRepository: UserReadRepository
) {

    fun handle(query: GetUserByEmailQuery): UserReadModel {
        return userReadRepository.findByEmail(query.email)
            ?: throw RuntimeException("User not found with email ${query.email}")
    }
}
