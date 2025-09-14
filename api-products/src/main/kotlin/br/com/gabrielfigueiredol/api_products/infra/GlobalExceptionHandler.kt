package br.com.gabrielfigueiredol.api_products.infra

import br.com.gabrielfigueiredol.api_products.exceptions.FailedBuyException
import br.com.gabrielfigueiredol.api_products.exceptions.FailedToAddQuantityException
import br.com.gabrielfigueiredol.api_products.exceptions.ProductNotFoundException
import br.com.gabrielfigueiredol.api_products.service.ProductService
import com.fasterxml.jackson.databind.exc.MismatchedInputException
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    companion object {
        private val logger: Logger = LoggerFactory.getLogger(ProductService::class.java)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleValidationExceptions(ex: MethodArgumentNotValidException): ResponseEntity<Map<String, String?>> {
        val errors = ex.bindingResult.fieldErrors.associate { it.field to it.defaultMessage }
        logger.error("Erro na conversão do json: ", ex)
        return ResponseEntity(errors, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleJsonParseException(ex: HttpMessageNotReadableException): ResponseEntity<Map<String, String?>> {
        val errors = mutableMapOf<String, String?>()
        val cause = ex.cause
        if (cause is MismatchedInputException) {
            val fieldName = cause.path.joinToString(".") { it.fieldName ?: "?" }
            errors[fieldName] = "Campo obrigatório não enviado"
        } else {
            errors["json"] = "JSON inválido ou mal formatado"
        }
        logger.error("Erro na conversão do json: ", ex)
        return ResponseEntity(errors, HttpStatus.BAD_REQUEST)
    }

    @ExceptionHandler(ProductNotFoundException  ::class)
    fun handleProductNotFound(ex: ProductNotFoundException): ResponseEntity<String> {
        logger.error(ex.message, ex)
        return ResponseEntity(ex.message, HttpStatus.NOT_FOUND)
    }

    @ExceptionHandler(FailedBuyException::class)
    fun handleFailedBuy(ex: FailedBuyException): ResponseEntity<String> {
        logger.error(ex.message, ex)
        return ResponseEntity(ex.message, HttpStatus.CONFLICT)
    }

    @ExceptionHandler(FailedToAddQuantityException::class)
    fun handleFailedToAddQuantity(ex: FailedToAddQuantityException): ResponseEntity<String> {
        logger.error(ex.message, ex)
        return ResponseEntity(ex.message, HttpStatus.INTERNAL_SERVER_ERROR)
    }
}