package com.prnl.democqrsrice.repository

import com.prnl.democqrsrice.projection.user.UserReadModel
import org.springframework.data.mongodb.repository.MongoRepository

interface UserReadRepository : MongoRepository<UserReadModel, String> {

    fun findByEmail(email: String): UserReadModel?
}
