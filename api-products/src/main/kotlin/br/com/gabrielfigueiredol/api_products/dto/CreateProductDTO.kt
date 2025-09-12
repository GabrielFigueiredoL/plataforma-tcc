package br.com.gabrielfigueiredol.api_products.dto

import com.fasterxml.jackson.annotation.JsonProperty
import jakarta.validation.constraints.DecimalMin
import jakarta.validation.constraints.Min
import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.NotNull
import java.math.BigDecimal

data class CreateProductDTO(
    @field:NotBlank(message = "Nome deve ser preenchido")
    val name: String,
    @field:NotBlank(message = "Descrição deve ser preenchido")
    val description: String,
    @field:NotNull(message = "O preço é obrigatório")
    @field:DecimalMin(value = "0.0", inclusive = false, message = "O preço deve ser maior que zero")
    val price: BigDecimal,
    @field:Min(value = 0, message = "A quantidade não pode ser negativa")
    val quantity: Int,
)
