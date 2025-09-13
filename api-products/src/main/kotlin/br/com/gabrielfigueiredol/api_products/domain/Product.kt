package br.com.gabrielfigueiredol.api_products.domain

import de.huxhorn.sulky.ulid.ULID
import java.math.BigDecimal
import java.time.LocalDateTime

data class Product (
    val id: String = ULID().nextULID(),
    val name: String,
    val description: String,
    val price: BigDecimal,
    val quantity: Int,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null,
    val isActive: Boolean = true
)