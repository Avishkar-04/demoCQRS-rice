package com.prnl.democqrsrice.exception

import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {

    @ExceptionHandler(NotFoundException::class)
    fun handleNotFound(ex: NotFoundException): ResponseEntity<Map<String, String>> {
        return ResponseEntity(
            mapOf("error" to ex.message!!),
            HttpStatus.NOT_FOUND
        )
    }

    @ExceptionHandler(DomainException::class)
    fun handleDomain(ex: DomainException): ResponseEntity<Map<String, String>> {
        return ResponseEntity(
            mapOf("error" to ex.message!!),
            HttpStatus.BAD_REQUEST
        )
    }

    @ExceptionHandler(Exception::class)
    fun handleGeneric(ex: Exception): ResponseEntity<Map<String, String>> {
        return ResponseEntity(
            mapOf("error" to "Internal server error"),
            HttpStatus.INTERNAL_SERVER_ERROR
        )
    }
}
