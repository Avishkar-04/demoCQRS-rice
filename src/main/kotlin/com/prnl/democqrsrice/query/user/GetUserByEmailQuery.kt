package com.prnl.democqrsrice.query.user

/**
 * Query = read intent
 */
data class GetUserByEmailQuery(
    val email: String
)
