package br.com.gabrielfigueiredol.api_products.dto

import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank

data class AddProductsQuantityDTO(
    @field:NotBlank(message = "id deve ser preenchido")
    val id: String,
    @field:Min(value = 1, message = "A quantidade não pode ser negativa ou igual a 0")
    val quantity: Int,
)
