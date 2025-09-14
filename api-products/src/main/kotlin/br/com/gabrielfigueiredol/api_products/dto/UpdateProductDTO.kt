package br.com.gabrielfigueiredol.api_products.dto

import jakarta.validation.constraints.DecimalMin
import java.math.BigDecimal

data class UpdateProductDTO(
    val name: String? = null,
    val description: String? = null,
    @field:DecimalMin(value = "0.0", inclusive = false, message = "O preço deve ser maior que zero")
    val price: BigDecimal? = null,
)
