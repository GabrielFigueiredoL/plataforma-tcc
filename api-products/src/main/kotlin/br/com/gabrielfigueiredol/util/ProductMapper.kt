package br.com.gabrielfigueiredol.util

import br.com.gabrielfigueiredol.api_products.domain.Product
import java.math.BigDecimal
import java.sql.ResultSet
import java.time.Instant

object ProductMapper {
    fun fromResultSet(rs: ResultSet): Product {
        return Product(
            id = rs.getString("id"),
            name = rs.getString("name"),
            description = rs.getString("description"),
            price = rs.getBigDecimal("price") ?: BigDecimal.ZERO,
            quantity = rs.getInt("quantity"),
            createdAt = rs.getTimestamp("created_at").toLocalDateTime(),
            updatedAt = rs.getTimestamp("updated_at").toLocalDateTime(),
            isActive = rs.getBoolean("is_active")
        )
    }
}