package com.prnl.democqrsrice.projection.user

import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "user_read")
data class UserReadModel(

    @Id
    val userId: String,

    val name: String,

    val email: String
)
